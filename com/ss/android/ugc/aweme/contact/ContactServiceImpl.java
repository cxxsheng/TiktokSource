package com.ss.android.ugc.aweme.contact;

import X.AbstractC19351210gV;
import X.AnonymousClass0346;
import X.C0FGY;
import X.C0W3K;
import X.C102Q;
import X.C105T;
import X.C19343910fK;
import X.C19354510h2;
import X.C537970Kwa;
import X.C821350W3u;
import X.InterfaceC1021050cZI;
import X.InterfaceC1149710fuo;
import X.InterfaceC1161740gED;
import X.InterfaceC1682470tm6;
import X.InterfaceC192227102c;
import X.InterfaceC19333710dg;
import X.InterfaceC821080W2t;
import X.InterfaceC821240W3j;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.contactsKit.internal.AutoGrantUidPermissionHelper;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.concatadapter.ConcatAdapter;
import com.ss.android.ugc.aweme.contact.api.IContactService;
import com.ss.android.ugc.aweme.contact.experiment.ContactAuthorizationConfigSetting;
import com.ss.android.ugc.aweme.contact.experiment.ContactGuideOptImgUrl;
import com.ss.android.ugc.aweme.contact.keva.ContractUserSettingService;
import com.ss.android.ugc.aweme.contact.permission.AutoGrantContactUidPermissionHelper;
import com.ss.android.ugc.aweme.contact.permission.delegate.ContactPermissionDelegate;
import com.ss.android.ugc.aweme.contact.permission.delegate.ContactPermissionRequestAction;
import com.ss.android.ugc.aweme.contact.service.ContactListServiceImpl;
import com.ss.android.ugc.aweme.contact.service.ContactPermissionListenerManager;
import com.ss.android.ugc.aweme.contact.synccontactnames.SyncContactFriendNamesServiceImpl;
import com.ss.android.ugc.aweme.contact.ui.BigContactGuideView;
import com.ss.android.ugc.aweme.contact.ui.BigContactGuideViewNew;
import com.ss.android.ugc.aweme.contact.ui.ContactsActivity;
import com.ss.android.ugc.aweme.contact.utils.DouyinContactPermissionDialogHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes33.dex */
public final class ContactServiceImpl implements IContactService {
    public static volatile ContactServiceImpl LIZ;

    public static ContactServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (ContactServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ContactServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC19333710dg LIZ() {
        return new InterfaceC19333710dg() { // from class: X.10gR
            @Override // X.InterfaceC19333710dg
            public final boolean LJIIIZ() {
                return C19351010gT.LIZ;
            }

            @Override // X.InterfaceC19333710dg
            public final boolean LJII() {
                return C19351010gT.LIZIZ();
            }

            @Override // X.InterfaceC19333710dg
            public final String LIZIZ() {
                String str = C602902Gq.LIZ;
                String str2 = C602902Gq.LIZ;
                if (TextUtils.isEmpty(str2)) {
                    return "https://sf3-dycdn-tos.pstatp.com/obj/im-resource/img_dialog_contacts.png";
                }
                return str2;
            }

            @Override // X.InterfaceC19333710dg
            public final void LIZJ() {
                Keva keva = C19350910gS.LIZ;
                C19350910gS.LIZIZ.clear();
                C19350910gS.LIZJ.clear();
                C19350910gS.LIZLLL.clear();
                C19350910gS.LIZ.clear();
            }

            @Override // X.InterfaceC19333710dg
            public final void LJIIJ(C19353010gn params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C19352810gl.LIZ(params);
            }

            @Override // X.InterfaceC19333710dg
            public final DouyinContactPermissionDialogHelper LIZ(Context context, C1146020for mobParams) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                return new DouyinContactPermissionDialogHelper(context, mobParams);
            }

            @Override // X.InterfaceC19333710dg
            public final void LJIIIIZZ(FragmentActivity context, C1146020for mobParams) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                C19356410hL.LIZ(context, mobParams, null);
            }

            @Override // X.InterfaceC19333710dg
            public final BigContactGuideView LJFF(Context context, C19330710dC param) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(param, "param");
                BigContactGuideView bigContactGuideView = new BigContactGuideView(context);
                bigContactGuideView.LIZIZ(param);
                return bigContactGuideView;
            }

            @Override // X.InterfaceC19333710dg
            public final AbstractDialog LIZLLL(Context context, C1146020for mobParams, C1148410fsi c1148410fsi) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                return C1148430fsk.LIZ(context, mobParams, c1148410fsi);
            }

            @Override // X.InterfaceC19333710dg
            public final Intent LJ(Context context, String str, boolean z) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intent intentZ3 = ContactsActivity.Z3(context, str, z);
                Intrinsics.checkNotNullExpressionValue(intentZ3, "getIntent(...)");
                return intentZ3;
            }

            @Override // X.InterfaceC19333710dg
            public final BigContactGuideViewNew LJI(Context context, C19330710dC param, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(param, "param");
                BigContactGuideViewNew bigContactGuideViewNew = new BigContactGuideViewNew(context, i);
                bigContactGuideViewNew.LIZIZ(param);
                return bigContactGuideViewNew;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final C0W3K LIZIZ() {
        return new C0W3K() { // from class: X.10h1
            @Override // X.C0W3K
            public final void LJ() {
                AutoGrantContactUidPermissionHelper.LIZ();
            }

            @Override // X.C0W3K
            public final boolean LIZ() {
                ContactPermissionDelegate.LIZ.getClass();
                return C19440310us.LIZIZ();
            }

            @Override // X.C0W3K
            public final int LIZIZ() {
                ContactPermissionDelegate.LIZ.getClass();
                if (C19440310us.LIZIZ()) {
                    return 1;
                }
                return 2;
            }

            @Override // X.C0W3K
            public final int LIZLLL() {
                ContactPermissionDelegate.LIZ.getClass();
                return ContactPermissionDelegate.LIZ();
            }

            @Override // X.C0W3K
            public final boolean LJIIIIZZ() {
                Keva keva = C537970Kwa.LIZ;
                return C537970Kwa.LIZ.getBoolean("did_contact_permission_refused", false);
            }

            @Override // X.C0W3K
            public final void LJI(C19354910h6 request) {
                Intrinsics.checkNotNullParameter(request, "request");
                ALog.i("test_zrl", "requestContactsPermission inner");
                if (request.LJII) {
                    new ContactPermissionRequestAction(request).LIZIZ();
                    return;
                }
                ContactPermissionDelegate.LIZ.getClass();
                int i = request.LIZLLL;
                if (ContactPermissionDelegate.LIZ() == 2 && i == 2) {
                    ContactPermissionDelegate.LJII(true);
                }
                int iLIZ = ContactPermissionDelegate.LIZ();
                if (iLIZ >= i) {
                    InterfaceC19353310gq interfaceC19353310gq = request.LJ;
                    if (interfaceC19353310gq == null) {
                        return;
                    }
                    interfaceC19353310gq.onSuccess();
                    return;
                }
                if (iLIZ != 1) {
                    if (iLIZ != 2) {
                        return;
                    }
                    ContactPermissionDelegate.LJFF(request);
                    return;
                }
                ContactPermissionDelegate.LJI(request);
            }

            @Override // X.C0W3K
            public final void LJFF(LifecycleOwner lifecycleOwner, Observer<Boolean> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                ContactPermissionListenerManager.LIZ.LIZ(lifecycleOwner, observer);
            }

            @Override // X.C0W3K
            public final void LIZJ(LifecycleOwner owner, Function1<? super Boolean, Unit> listener) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                Intrinsics.checkNotNullParameter(listener, "listener");
                RelationLog.i("AutoGrantContactUidPermissionKeva", "markUseNewStrategyPathFlag");
                C103E.LIZJ().storeBoolean("key_use_new_grant_strategy_path_flag", true);
                RelationLog.i("AutoGrantContactUidPermissionKeva", "markForceTryAutoGrantPathFlag");
                C103E.LIZJ().storeBoolean("key_force_try_auto_grant_path_flag", true);
                C194855115e.LIZ("ContactsKit.registerOneShotUidPermissionStateWhenAppForeground");
                AutoGrantUidPermissionHelper.LIZJ(owner, listener);
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [T, X.10h2] */
            @Override // X.C0W3K
            public final void LJII(FragmentActivity activity, TokenCert cert, final boolean z, final String str, final String str2, final Function1 callback) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(cert, "cert");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (EzPermission.isGranted(activity, "android.permission.READ_CONTACTS")) {
                    callback.invoke(Boolean.TRUE);
                    return;
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (StringUtilsKt.isNonNullOrEmpty(str) && StringUtilsKt.isNonNullOrEmpty(str2)) {
                    final ?? c19354510h2 = new C19354510h2(activity);
                    objectRef.element = c19354510h2;
                    if (str == null) {
                        str = "";
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    c19354510h2.LIZJ.postDelayed(new Runnable() { // from class: X.10hC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!c19354510h2.LIZ.isFinishing()) {
                                C19354510h2 c19354510h22 = c19354510h2;
                                c19354510h22.LIZLLL = true;
                                c19354510h22.LIZIZ.LJIIL(str, str2);
                            }
                        }
                    }, 300L);
                }
                ContactPermissionDelegate contactPermissionDelegate = ContactPermissionDelegate.LIZ;
                Function2<Boolean, Boolean, Unit> function2 = new Function2<Boolean, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.contact.service.PermissionServiceImpl$requestSystemPermission$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
                        boolean zBooleanValue = bool.booleanValue();
                        bool2.booleanValue();
                        C19354510h2 c19354510h22 = objectRef.element;
                        if (c19354510h22 != null) {
                            QmiHandler.removeCallbacksAndMessages2(c19354510h22.LIZJ, null);
                            if (c19354510h22.LIZLLL) {
                                c19354510h22.LIZIZ.LIZJ();
                            }
                            c19354510h22.LIZLLL = false;
                        }
                        if (z) {
                            C102Q.LIZ(zBooleanValue);
                        }
                        Keva keva = C537970Kwa.LIZ;
                        boolean z2 = !z;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setDisableLaunchGrantUidPermission, ");
                        sb.append(z2);
                        ALog.i("social_contact", StringBuilderCache.release(sb));
                        C537970Kwa.LIZ.storeBoolean("disable_launch_grant_uid_permission", z2);
                        callback.invoke(Boolean.valueOf(zBooleanValue));
                        return Unit.INSTANCE;
                    }
                };
                contactPermissionDelegate.getClass();
                ContactPermissionDelegate.LJ(activity, cert, function2);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC821080W2t LIZLLL() {
        return new InterfaceC821080W2t() { // from class: X.10b2
            @Override // X.InterfaceC821080W2t
            public final boolean LIZ() {
                C19317110b0.LIZ.getClass();
                return C19317110b0.LIZ().LIZIZ();
            }

            @Override // X.InterfaceC821080W2t
            public final boolean LIZIZ() {
                C19317110b0.LIZ.getClass();
                return C19317110b0.LIZ().LIZJ();
            }

            @Override // X.InterfaceC821080W2t
            public final String LIZJ() {
                Lazy lazy = ContactGuideOptImgUrl.LIZ;
                return (String) ContactGuideOptImgUrl.LIZ.getValue();
            }

            @Override // X.InterfaceC821080W2t
            public final C781170Uds LIZLLL() {
                return (C781170Uds) ContactAuthorizationConfigSetting.LIZIZ.getValue();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC1021050cZI LJII() {
        return C19343910fK.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC192227102c LJIIIIZZ() {
        return new InterfaceC192227102c() { // from class: X.107p
            @Override // X.InterfaceC192227102c
            public final void LIZIZ() {
                C429501f0.LIZ().storeInt("key_contact_dislike_times", C429501f0.LIZ().getInt("key_contact_dislike_times", 0) + 1);
            }

            @Override // X.InterfaceC192227102c
            public final void LIZJ() {
                C429501f0.LIZ().storeInt("key_contact_show_times", C429501f0.LIZ().getInt("key_contact_show_times", 0) + 1);
            }

            @Override // X.InterfaceC192227102c
            public final boolean LIZ() {
                int iIntValue;
                int iIntValue2;
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("action", "checkout_insert_contact_item_condition");
                if (C19343610fH.LIZIZ.LIZIZ().LIZ()) {
                    eventJsonBuilderNewBuilder.addValuePair("result", "user have got full contact permission, there is no need to insert contact card");
                    ALog.e("recommend_inside_contact_card", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder.build()));
                    return false;
                }
                RelationService.INSTANCE.abService().LIZJ();
                if (!AccountProxyService.userService().getCurUser().isNeedAddrCard()) {
                    eventJsonBuilderNewBuilder.addValuePair("result", "user.isNeedAddCard == false");
                    ALog.e("recommend_inside_contact_card", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder.build()));
                    return false;
                }
                try {
                    C01Z8 c01z8 = C01Z8.LIZIZ;
                    Integer maxCloseTimes = c01z8.LIZ.getContactUploadUiLimits().getMaxCloseTimes();
                    Intrinsics.checkNotNullExpressionValue(maxCloseTimes, "getMaxCloseTimes(...)");
                    iIntValue2 = maxCloseTimes.intValue();
                    Integer maxDisplayTimes = c01z8.LIZ.getContactUploadUiLimits().getMaxDisplayTimes();
                    Intrinsics.checkNotNullExpressionValue(maxDisplayTimes, "getMaxDisplayTimes(...)");
                    iIntValue = maxDisplayTimes.intValue();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con21.se.rec141", "chinsrec2con17", "java/lang/Exception", ProfileManager.VERSION);
                    iIntValue = 0;
                    iIntValue2 = 0;
                }
                if (C429501f0.LIZ().getInt("key_contact_show_times", 0) >= iIntValue) {
                    eventJsonBuilderNewBuilder.addValuePair("result", "show time over the limit");
                    ALog.e("recommend_inside_contact_card", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder.build()));
                    return false;
                }
                if (C429501f0.LIZ().getInt("key_contact_dislike_times", 0) >= iIntValue2) {
                    eventJsonBuilderNewBuilder.addValuePair("result", "dislike time over the limit");
                    ALog.e("recommend_inside_contact_card", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder.build()));
                    return false;
                }
                eventJsonBuilderNewBuilder.addValuePair("result", "success and show contact card");
                ALog.i("recommend_inside_contact_card", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder.build()));
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC1682470tm6 LJIIJJI() {
        return new AbstractC19351210gV() { // from class: X.10fJ
        };
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC1161740gED LJIILJJIL() {
        return ContactListServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final C105T getMobService() {
        return new C105T() { // from class: X.10fI
            @Override // X.C105T
            public final void LIZ(C1146020for mobParams) {
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                C1124250fFk.LIZ("enter_phone_contacts_list", mobParams);
            }

            @Override // X.C105T
            public final void LIZIZ(C1146020for mobParams) {
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                C1124250fFk.LIZ("address_list_card", mobParams);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC821240W3j getMonitorService() {
        return C821350W3u.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final void LJFF() {
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0W3l
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "ContactAccountObserver";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                C19440310us.LIZJ("login");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                C19440310us.LIZJ("logout");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                C19440310us.LIZJ("switched");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final int LJIIIZ() {
        return ((Keva) ContractUserSettingService.LIZ.getValue()).getInt("contact_upload_frequency", -1024);
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final void LJIILIIL(int i) {
        ContractUserSettingService.LIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final String LJIIL(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ArrayDeque<Aweme> arrayDeque = ContactBigCardComponent.h;
        return AnonymousClass0346.LIZ(eventType);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            r3 = this;
            kotlin.collections.ArrayDeque<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = com.ss.android.ugc.aweme.contact.ContactBigCardComponent.h
            r2 = 1
            if (r4 == 0) goto L2a
            int r1 = r4.getAwemeType()
            r0 = 145(0x91, float:2.03E-43)
            if (r1 != r0) goto L1f
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r4.feedEventCardInfo
            if (r0 == 0) goto L28
            java.lang.String r1 = r0.businessId
        L13:
            com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel r0 = com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel.CONTACTS_BIG_CARD
            java.lang.String r0 = r0.getBusinessId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L27
        L1f:
            int r1 = r4.getAwemeType()
            r0 = 4010(0xfaa, float:5.619E-42)
            if (r1 != r0) goto L2a
        L27:
            return r2
        L28:
            r1 = 0
            goto L13
        L2a:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.contact.ContactServiceImpl.LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> LJI(C0FGY emptyAdapter, RecyclerView.Adapter<?> adapter) {
        Intrinsics.checkNotNullParameter(emptyAdapter, "emptyAdapter");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return new ConcatAdapter(ConcatAdapter.Config.LIZIZ, emptyAdapter, adapter);
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC1149710fuo LJ(Fragment fragment, String enterFrom, Function1<? super Triple<String, String, String>, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new SyncContactFriendNamesServiceImpl(fragment, enterFrom, function1, function0);
    }
}
