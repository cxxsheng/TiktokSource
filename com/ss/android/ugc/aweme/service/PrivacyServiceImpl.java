package com.ss.android.ugc.aweme.service;

import X.AnonymousClass1149;
import X.AnonymousClass1167;
import X.C112O;
import X.C114C;
import X.C114G;
import X.C1301290jrI;
import X.C19362310iI;
import X.C1FTD;
import X.C21019085e;
import X.C21629519e6;
import X.C2397761Imx;
import X.C3301019s;
import X.C820240Vzn;
import X.C855730Xaq;
import X.InterfaceC1024670cf8;
import X.InterfaceC1232160i3n;
import X.InterfaceC1921550zzi;
import X.InterfaceC19301810Wn;
import X.InterfaceC748960TJj;
import X.InterfaceC821760W5j;
import Y.ACListenerS5S1300000_19;
import Y.AFunctionS452S0100000_19;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.privacy.publish.AwemePermissionMonitor;
import com.ss.android.ugc.aweme.privacy.publish.PrivacyPermissionPublishCompleteServiceImpl;
import com.ss.android.ugc.aweme.privacy.publish.ReportWhenPanelPermissionDiffSwitch;
import com.ss.android.ugc.aweme.privacy.service.IPrivacyService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ItemData;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import com.ss.android.ugc.aweme.setting.api.BlackApiManager;
import com.ss.android.ugc.aweme.setting.callback.AutoAcceptReverseSettingCallback;
import com.ss.android.ugc.aweme.setting.privacy.browserecord.BrowseRecordSettingManager;
import com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingManager;
import com.ss.android.ugc.aweme.setting.privacy.profilevisitor.ProfileVisitorSettingManager;
import com.ss.android.ugc.aweme.setting.repository.SecretAccountRepo;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.ui.PrivacyActivity;
import com.ss.android.ugc.aweme.setting.ui.PrivacySettingCommonDialogFragment;
import com.ss.android.ugc.aweme.setting.ui.PrivateAccountSettingDialog;
import com.ss.android.ugc.aweme.setting.ui.mention.MentionPrivacyManageFragment;
import com.ss.android.ugc.aweme.setting.ui.widget.PrivacyUserPermissionDialogFragment;
import com.ss.android.ugc.aweme.setting.utils.RecommendStatusHelper;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.ReduceRecommendFilter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class PrivacyServiceImpl implements IPrivacyService {
    public static volatile PrivacyServiceImpl LIZ;

    public static PrivacyServiceImpl LJJIII() {
        if (LIZ == null) {
            synchronized (PrivacyServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PrivacyServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final InterfaceC748960TJj LIZJ() {
        return PrivacyPermissionPublishCompleteServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final InterfaceC1024670cf8 LJIIIIZZ() {
        return ReduceRecommendFilter.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final InterfaceC1232160i3n LJIIIZ() {
        return new InterfaceC1232160i3n() { // from class: X.10VS
            public static boolean LIZJ(User user, String str) {
                if (!C1DCZ.LIZIZ.LIZ().LJI(user, str) && !PrivacyPermissionService.LIZIZ.LJJ()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1232160i3n
            public final String LIZIZ(User user, String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                InterfaceC19301810Wn interfaceC19301810WnLJIJI = AnonymousClass1164.LIZIZ.LJIJI();
                boolean zLJJII = C19362310iI.LIZIZ.LJJII();
                if (interfaceC19301810WnLJIJI.LJI(user, scene)) {
                    if (zLJJII && LIZJ(user, scene) && C192188100p.LIZ(1, user) == 1) {
                        return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111a1d, interfaceC19301810WnLJIJI.LJIILIIL(user));
                    }
                    return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111a1d, interfaceC19301810WnLJIJI.LIZIZ(user));
                }
                if (zLJJII && LIZJ(user, scene) && user != null && C192188100p.LIZ(1, user) == 1) {
                    return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111a1d, interfaceC19301810WnLJIJI.LJIIZILJ(user));
                }
                if (interfaceC19301810WnLJIJI.LJIJI(user, scene)) {
                    if (zLJJII && LIZJ(user, scene) && C192188100p.LIZ(2, user) == 1) {
                        return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111a1d, interfaceC19301810WnLJIJI.LJIIJ(user));
                    }
                    return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111a1d, interfaceC19301810WnLJIJI.LJFF(user));
                }
                if (zLJJII && LIZJ(user, scene) && user != null && C192188100p.LIZ(2, user) == 1) {
                    return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111a1d, interfaceC19301810WnLJIJI.LIZJ(user));
                }
                return null;
            }

            @Override // X.InterfaceC1232160i3n
            public final List LIZ(String str, List list, boolean z) {
                String aid;
                String uid;
                User author;
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        Aweme aweme = (Aweme) obj;
                        if (aweme != null && (author = aweme.getAuthor()) != null) {
                            uid = author.getUid();
                        } else {
                            uid = null;
                        }
                        if (Intrinsics.areEqual(uid, str) && z == C21629519e6.LJJJZ(aweme)) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Aweme aweme2 = (Aweme) it.next();
                        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                            aid = "";
                        }
                        arrayList2.add(aid);
                    }
                    return arrayList2;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final InterfaceC821760W5j LJIIJJI() {
        return new InterfaceC821760W5j() { // from class: X.0W1x
            @Override // X.InterfaceC821760W5j
            public final void LJIIJ() {
            }

            @Override // X.InterfaceC821760W5j
            public final void LJI() {
                C0W28.LIZLLL();
            }

            @Override // X.InterfaceC821760W5j
            public final PrivacySettingManager LJIIIIZZ() {
                return PrivacySettingManager.INSTANCE;
            }

            @Override // X.InterfaceC821760W5j
            public final Class<? extends Activity> LJIIIZ() {
                return PrivacyActivity.class;
            }

            @Override // X.InterfaceC821760W5j
            public final boolean LJFF() {
                return C3301019s.LIZ();
            }

            @Override // X.InterfaceC821760W5j
            public final boolean LJIILJJIL() {
                return C805902yc.LIZ();
            }

            @Override // X.InterfaceC821760W5j
            public final MentionPrivacyManageFragment LJIILLIIL() {
                return new MentionPrivacyManageFragment();
            }

            @Override // X.InterfaceC821760W5j
            public final MutableLiveData<Integer> LJIJ() {
                FragmentActivity fragmentActivity;
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (!(currentActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) currentActivity) == null) {
                    return null;
                }
                Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
                C0W02.LIZ(fragmentActivity).getClass();
                return PrivacySettingViewModel.gl1();
            }

            @Override // X.InterfaceC821760W5j
            public final List<Object> LJIIZILJ() {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new C0W5X[]{new C0W5X() { // from class: X.0W0X
                    @Override // X.C0W5X
                    public final boolean S() {
                        return false;
                    }

                    @Override // X.C0W5X
                    public final void onFailed(Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // X.C0W5X
                    public final void onSuccess(PushSettings settings) {
                        Intrinsics.checkNotNullParameter(settings, "settings");
                        Integer numLLLLIIL = settings.LLLLIIL();
                        if (numLLLLIIL != null) {
                            C0W1N.LIZIZ.LIZJ(numLLLLIIL.intValue(), "favorite_on_item_permission");
                        }
                        C0W1N c0w1n = C0W1N.LIZIZ;
                        c0w1n.LIZJ(settings.LLIZ(), "favorite_on_item_permission_experiment");
                        c0w1n.LIZJ(settings.LLLLLLZ(), "music");
                        c0w1n.LIZJ(settings.LLJILLL(), "following_and_follower_list");
                        c0w1n.LIZJ(settings.LLILZLL(), "fans_page");
                        MateAddPermissionSettingManager mateAddPermissionSettingManager = MateAddPermissionSettingManager.LIZ;
                        int iIntValue = 0;
                        if (MateAddPermissionSettingManager.LIZLLL()) {
                            MateAddPermissionSettingManager.LIZ(settings.LLLLLJIL(), false);
                        }
                        c0w1n.LIZJ(settings.LLJJJJ(), "key_can_be_searched_by_stranger");
                        Integer numLLIIZ = settings.LLIIZ();
                        if (numLLIIZ != null) {
                            c0w1n.LIZJ(numLLIIZ.intValue(), "mobile_search");
                        }
                        Integer num = settings.W5;
                        if (num != null) {
                            c0w1n.LIZJ(num.intValue(), "key_can_be_searched_by_share");
                        }
                        Integer numLLJJJIL = settings.LLJJJIL();
                        if (numLLJJJIL != null) {
                            c0w1n.LIZJ(numLLJJJIL.intValue(), "key_appear_in_others_list");
                        }
                        c0w1n.LIZJ(settings.LLLLLZL(), "key_phone_number_protect");
                        c0w1n.LIZJ(settings.LLJJIJIL(), "goods_rec_to_friend");
                        c0w1n.LIZJ(settings.LLILLIZIL(), "entertainment_tab");
                        c0w1n.LIZJ(settings.LLJJIJIIJIL(), "game_privacy");
                        if (settings.LJLZ() == 1) {
                            C430301f8.LIZ().storeBoolean("key_boolean_ever_set", true);
                        }
                        Integer numLJLLLLLL = settings.LJLLLLLL();
                        if (numLJLLLLLL != null) {
                            iIntValue = numLJLLLLLL.intValue();
                        }
                        c0w1n.LIZJ(iIntValue, "disable_favorite_permission");
                        PrivacySettingManager.INSTANCE.setFollowDisableIronFansStatus(Intrinsics.areEqual(settings.LLJI(), Boolean.TRUE) ? 1 : 0);
                    }
                }, new C0W5X() { // from class: X.0W1t
                    @Override // X.C0W5X
                    public final boolean S() {
                        return false;
                    }

                    @Override // X.C0W5X
                    public final void onFailed(Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // X.C0W5X
                    public final void onSuccess(PushSettings settings) {
                        Intrinsics.checkNotNullParameter(settings, "settings");
                        int iLJJLIIIJLLLLLLLZ = settings.LJJLIIIJLLLLLLLZ();
                        if (iLJJLIIIJLLLLLLLZ != -1) {
                            BrowseRecordSettingManager.LIZJ().storeInt("agree_video_store_view", iLJJLIIIJLLLLLLLZ);
                        }
                    }
                }, new AutoAcceptReverseSettingCallback(), new C0W5X() { // from class: X.0W1u
                    @Override // X.C0W5X
                    public final boolean S() {
                        return false;
                    }

                    @Override // X.C0W5X
                    public final void onFailed(Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ProfileVisitorSettingCallback onFailed: e: ");
                        sb.append(e.getMessage());
                        CrashlyticsWrapper.logExcludePoorDevice(6, "ProfileVisitorSettingCallback", StringBuilderCache.release(sb));
                    }

                    @Override // X.C0W5X
                    public final void onSuccess(PushSettings settings) {
                        Intrinsics.checkNotNullParameter(settings, "settings");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ProfileVisitorSettingCallback onSuccess() ");
                        sb.append(settings.LLIIL());
                        CrashlyticsWrapper.logExcludePoorDevice(6, "ProfileVisitor", StringBuilderCache.release(sb));
                        ProfileVisitorSettingManager.LIZJ().storeInt("profile_visitor_permission", settings.LLIIL());
                        ProfileVisitorSettingManager.LIZJ().storeBoolean("has_init", true);
                    }
                }, C037B.a});
            }

            @Override // X.InterfaceC821760W5j
            public final Observable LIZIZ(ChatPermission chatPermission) {
                return BlackApiManager.LIZLLL("friend", true, chatPermission);
            }

            @Override // X.InterfaceC821760W5j
            public final Observable<BaseResponse> LJ(ChatPermission chatPermission) {
                return BlackApiManager.LIZJ(chatPermission);
            }

            @Override // X.InterfaceC821760W5j
            public final void LJIIJJI(int i) {
                RecommendStatusHelper.LIZ(i, null, null);
            }

            @Override // X.InterfaceC821760W5j
            public final void LIZJ(String enterFrom) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                C0W28.LIZ(enterFrom, "shake_status");
            }

            @Override // X.InterfaceC821760W5j
            public final PrivacySettingCommonDialogFragment LJIILIIL(C1464905hc builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new PrivacySettingCommonDialogFragment(builder);
            }

            @Override // X.InterfaceC821760W5j
            public final void LJIILL(String enterFrom) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                C0W28.LIZJ(enterFrom, "shake_status");
            }

            @Override // X.InterfaceC821760W5j
            public final void openShareBackFlowSettingDialog(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                C0W1A.LIZ(scene);
            }

            @Override // X.InterfaceC821760W5j
            public final Observable LJII(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                SecretAccountRepo.LIZ.getClass();
                Observable map = C411550FyA.LIZ(user, false).map(new AFunctionS452S0100000_19((Function1) AFLambdaS362S0000000_9.get$arr$(209), 28));
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                return map;
            }

            @Override // X.InterfaceC821760W5j
            public final Observable LJIIL(final int i, final String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.service.PrivacySettingServiceImpl$changePrivacySettings$1
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(final ObservableEmitter<Boolean> em) {
                        Intrinsics.checkNotNullParameter(em, "em");
                        C820240Vzn.LIZIZ(i, key, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.service.PrivacySettingServiceImpl$changePrivacySettings$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                em.onNext(Boolean.valueOf(bool.booleanValue()));
                                em.onComplete();
                                return Unit.INSTANCE;
                            }
                        });
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                return observableCreate;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC821760W5j
            public final void LJIJI(Context context, String enterFrom) {
                FragmentActivity fragmentActivity;
                int iIntValue;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && !fragmentActivity.isFinishing()) {
                    Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
                    C0W02.LIZ((FragmentActivity) context).getClass();
                    Integer num = (Integer) PrivacySettingViewModel.gl1().getValue();
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    ArrayList arrayList = new ArrayList();
                    ISettingControlItemDialog iSettingControlItemDialogCreateSettingControlItemDialog = C2397761Imx.LIZIZ.createSettingControlItemDialog(fragmentActivity, iIntValue, arrayList, null, null, null);
                    if (iSettingControlItemDialogCreateSettingControlItemDialog instanceof BottomSheetDialog) {
                        String string = fragmentActivity.getString(R.string.__res_0x7f116c5d);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        iSettingControlItemDialogCreateSettingControlItemDialog.setHeader(string);
                        ACListenerS5S1300000_19 aCListenerS5S1300000_19 = new ACListenerS5S1300000_19(iSettingControlItemDialogCreateSettingControlItemDialog, C0W02.LIZ(fragmentActivity), enterFrom, fragmentActivity, 0);
                        ItemData.Builder builder = new ItemData.Builder();
                        String string2 = fragmentActivity.getString(R.string.__res_0x7f117e69);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        builder.withTitle(string2);
                        builder.withViewId(R.id.uoh);
                        builder.withItemValue(0);
                        builder.withItemOnClickListener(aCListenerS5S1300000_19);
                        arrayList.add(builder.build());
                        ItemData.Builder builder2 = new ItemData.Builder();
                        String string3 = fragmentActivity.getString(R.string.__res_0x7f117e68);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        builder2.withTitle(string3);
                        builder2.withViewId(R.id.uog);
                        builder2.withItemValue(1);
                        builder2.withItemOnClickListener(aCListenerS5S1300000_19);
                        arrayList.add(builder2.build());
                        Dialog dialog = (Dialog) iSettingControlItemDialogCreateSettingControlItemDialog;
                        dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0W20
                            @Override // android.content.DialogInterface.OnCancelListener
                            public final void onCancel(DialogInterface dialogInterface) {
                            }
                        });
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                    }
                    C820880W1z.LIZ(enterFrom, "show");
                }
            }

            @Override // X.InterfaceC821760W5j
            public final void LJIJJ(FragmentManager fm, User user, int i, String enterFrom) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                PrivacyUserPermissionDialogFragment privacyUserPermissionDialogFragmentLIZ = C0XKS.LIZ(PrivacyUserPermissionDialogFragment.Companion, user, i, enterFrom);
                if (privacyUserPermissionDialogFragmentLIZ != null) {
                    privacyUserPermissionDialogFragmentLIZ.show(fm, "PrivacyUserPermissionDialogFragment");
                }
            }

            @Override // X.InterfaceC821760W5j
            public final PrivateAccountSettingDialog LIZLLL(FragmentActivity activity, boolean z, String str, String str2, String str3, String str4, Function1 callback) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (z) {
                    C820870W1y c820870W1y = new C820870W1y(activity);
                    c820870W1y.LIZIZ = str;
                    c820870W1y.LIZJ = str2;
                    c820870W1y.LIZLLL = str3;
                    c820870W1y.LJ = str4;
                    c820870W1y.LJFF = callback;
                    return new PrivateAccountSettingDialog(c820870W1y.LIZ, c820870W1y.LIZIZ, c820870W1y.LIZJ, c820870W1y.LIZLLL, c820870W1y.LJ, c820870W1y.LJFF);
                }
                C820870W1y c820870W1y2 = new C820870W1y(activity);
                c820870W1y2.LIZIZ = str;
                c820870W1y2.LIZJ = str2;
                c820870W1y2.LIZLLL = str3;
                c820870W1y2.LJ = str4;
                c820870W1y2.LJFF = new ALambdaS492S0200000_19(callback, (Function1<? super Integer, Unit>) activity, (Activity) 99);
                return new PrivateAccountSettingDialog(c820870W1y2.LIZ, c820870W1y2.LIZIZ, c820870W1y2.LIZJ, c820870W1y2.LIZLLL, c820870W1y2.LJ, c820870W1y2.LJFF);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final AnonymousClass1149 LJIILLIIL() {
        return new AnonymousClass1149() { // from class: X.0Fy5
            @Override // X.AnonymousClass1149
            public final Observable LIZJ() {
                return BrowseRecordSettingManager.LIZIZ(true);
            }

            @Override // X.AnonymousClass1149
            public final boolean LIZ() {
                if (BrowseRecordSettingManager.LIZLLL() == 1) {
                    return true;
                }
                return false;
            }

            @Override // X.AnonymousClass1149
            public final Observable<BaseResponse> LIZIZ(boolean z) {
                return BrowseRecordSettingManager.LIZ(z);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final InterfaceC19301810Wn LJIJI() {
        return new InterfaceC19301810Wn() { // from class: X.10Wz
            public static final String LIZIZ;
            public static final String LIZJ;
            public static final String LIZLLL;
            public static final String LJ;
            public static final String LJFF;
            public static final String LJI;
            public static final String LJII;
            public static final String LJIIIIZZ;
            public static final String[] LJIIIZ;

            @Override // X.InterfaceC19301810Wn
            public final String LJIIL() {
                return LJ;
            }

            @Override // X.InterfaceC19301810Wn
            public final String LJIILJJIL() {
                return LJI;
            }

            @Override // X.InterfaceC19301810Wn
            public final int LJII() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.__res_0x7f060156);
            }

            public static String LIZ() {
                String strLJII;
                BrandService brandService = BrandService.INSTANCE;
                C19382710la c19382710laLIZ = FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZ();
                if (c19382710laLIZ == null || (strLJII = c19382710laLIZ.LJII()) == null) {
                    strLJII = "{social_brand}";
                }
                return brandService.getString(strLJII);
            }

            @Override // X.InterfaceC19301810Wn
            public final String LJ() {
                String stringValue = SettingsManager.getInstance().getStringValue("un_mate_can_see_story_text", "非朋友可以看最近 3 条{social_brand}封面");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                return BrandService.INSTANCE.getString(stringValue);
            }

            @Override // X.InterfaceC19301810Wn
            public final String LJIIJJI() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LIZIZ);
                sb.append(LIZ());
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC19301810Wn
            public final String LJIILLIIL() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LIZJ);
                sb.append(LIZ());
                return StringBuilderCache.release(sb);
            }

            static {
                String str;
                String str2;
                String str3;
                String str4;
                String str5;
                String str6;
                String str7;
                String str8;
                if (C233000oP.LIZ()) {
                    str = "不看他(她)的";
                } else {
                    str = "不看 Ta 的";
                }
                LIZIZ = str;
                if (C233000oP.LIZ()) {
                    str2 = "不让他(她)看";
                } else {
                    str2 = "不让 Ta 看";
                }
                LIZJ = str2;
                C233000oP.LIZ();
                if (C233000oP.LIZ()) {
                    str3 = "恢复让他(她)看";
                } else {
                    str3 = "恢复让 Ta 看";
                }
                LIZLLL = str3;
                if (C233000oP.LIZ()) {
                    str4 = "不看他(她)的作品";
                } else {
                    str4 = "不看 Ta 的作品";
                }
                LJ = str4;
                if (C233000oP.LIZ()) {
                    str5 = "不看他(她)的内容";
                } else {
                    str5 = "不看 Ta 的内容";
                }
                LJFF = str5;
                if (C233000oP.LIZ()) {
                    str6 = "不让他(她)看作品";
                } else {
                    str6 = "不让 Ta 看作品";
                }
                LJI = str6;
                if (C233000oP.LIZ()) {
                    str7 = "恢复看他(她)的作品";
                } else {
                    str7 = "恢复看 Ta 的作品";
                }
                LJII = str7;
                if (C233000oP.LIZ()) {
                    str8 = "恢复让他(她)看作品";
                } else {
                    str8 = "恢复让 Ta 看作品";
                }
                LJIIIIZZ = str8;
                LJIIIZ = new String[]{"profile_visitor", "fans", "fans_notice"};
            }

            @Override // X.InterfaceC19301810Wn
            public final String LIZIZ(User user) {
                return C19294910Tw.LJII(user, LJI);
            }

            @Override // X.InterfaceC19301810Wn
            public final String LIZLLL(User user) {
                return C19294910Tw.LJII(user, LJIIIIZZ);
            }

            @Override // X.InterfaceC19301810Wn
            public final String LJFF(User user) {
                return C19294910Tw.LJII(user, LJ);
            }

            @Override // X.InterfaceC19301810Wn
            public final String LJIIIIZZ(User user) {
                return C19294910Tw.LJII(user, LJFF);
            }

            @Override // X.InterfaceC19301810Wn
            public final String LJIILL(User user) {
                return C19294910Tw.LJII(user, LJII);
            }

            @Override // X.InterfaceC19301810Wn
            public final String LIZJ(User user) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C19294910Tw.LJII(user, LIZIZ));
                sb.append(LIZ());
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC19301810Wn
            public final String LJIIIZ(User user) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C19294910Tw.LJII(user, LIZLLL));
                sb.append(LIZ());
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC19301810Wn
            public final String LJIIJ(User user) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C19294910Tw.LJII(user, LIZIZ));
                sb.append("作品、");
                sb.append(LIZ());
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC19301810Wn
            public final String LJIILIIL(User user) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C19294910Tw.LJII(user, LIZJ));
                sb.append("作品、");
                sb.append(LIZ());
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC19301810Wn
            public final String LJIIZILJ(User user) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C19294910Tw.LJII(user, LIZJ));
                sb.append(LIZ());
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC19301810Wn
            public final void LJIJ(C10X0 param) {
                User user;
                String str;
                Intrinsics.checkNotNullParameter(param, "param");
                String str2 = param.LIZ;
                if (str2 == null || StringsKt__StringsKt.isBlank(str2) || (user = param.LIZIZ) == null) {
                    return;
                }
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                if (Intrinsics.areEqual(str2, appContextManager.getApplicationContext().getString(R.string.__res_0x7f111a1d, LIZIZ(user)))) {
                    str = "exclude";
                } else if (!Intrinsics.areEqual(str2, appContextManager.getApplicationContext().getString(R.string.__res_0x7f111a1d, LJFF(user)))) {
                    return;
                } else {
                    str = "mute";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", param.LIZJ);
                eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, str);
                eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
                eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("relation_privacy_setting_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.NotSeeHelper", "com.ss.android.ugc.aweme.utils.NotSeeHelper", "mobNotSeeViewImpressionIfNeeded", "(Lcom/ss/android/ugc/aweme/privacy/api/MobNotSeeViewImpressionIfNeededParam;)V", "0");
            }

            @Override // X.InterfaceC19301810Wn
            public final boolean LJI(User user, String pageName) {
                Intrinsics.checkNotNullParameter(pageName, "pageName");
                if (!ArraysKt___ArraysKt.contains(LJIIIZ, pageName) || user == null || user.userNotShow != 2) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC19301810Wn
            public final boolean LJIJI(User user, String pageName) {
                Intrinsics.checkNotNullParameter(pageName, "pageName");
                if (!ArraysKt___ArraysKt.contains(LJIIIZ, pageName) || user == null || user.userNotSee != 1) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final AnonymousClass1167 LJJIFFI() {
        return new AnonymousClass1167() { // from class: X.0Fy7
            @Override // X.AnonymousClass1167
            public final boolean LIZJ() {
                return ProfileVisitorSettingManager.LIZJ().getBoolean("has_init", false);
            }

            @Override // X.AnonymousClass1167
            public final boolean LIZLLL() {
                if (ProfileVisitorSettingManager.LIZJ().getInt("profile_visitor_permission", 0) != 1) {
                    return false;
                }
                return true;
            }

            @Override // X.AnonymousClass1167
            public final Observable<BaseResponse> LIZ(boolean z) {
                return ProfileVisitorSettingManager.LIZ(z);
            }

            @Override // X.AnonymousClass1167
            public final Observable<BaseResponse> LIZIZ(boolean z) {
                return ProfileVisitorSettingManager.LIZIZ(z);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final Observable<Boolean> LJFF() {
        PublishSubject<Boolean> publishSubject = C1301290jrI.LIZ;
        return C1301290jrI.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJIJJ() {
        return C3301019s.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final Map<String, String> getDefaultMapForMoment() {
        BrandService.INSTANCE.getClass();
        return BrandService.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJIILL() {
        return ABManager.getInstance().getBooleanValue(true, "detail_mate_permission_panel_isolate_enable", 31744, false);
    }

    public static IPrivacyService LJJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPrivacyService.class, false);
        if (serviceFromMap != null) {
            return (IPrivacyService) serviceFromMap;
        }
        return LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJIILIIL() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() || ComplianceServiceProvider.businessService().isGuestMode() || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJIILJJIL() {
        int iLIZ = C855730Xaq.LIZJ.LIZ(-1, "not_mate_can_see");
        if (iLIZ == -1) {
            PushSettings pushSettingsCache = C2397761Imx.LIZIZ.getPushSettingsCache();
            if (pushSettingsCache == null || pushSettingsCache.d6 != 1) {
                return false;
            }
            return true;
        }
        if (iLIZ != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final String LJIIZILJ() {
        String stringValue = SettingsManager.getInstance().getStringValue("profile_more_not_show_title", "不让他(她)看");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final String LJIJJLI() {
        String stringValue = SettingsManager.getInstance().getStringValue("profile_more_not_see_title", "不看他(她)");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJJ() {
        if (!ABManager.getInstance().getBooleanValue(false, "can_see_story_disable", 31744, false) || !C19362310iI.LIZIZ.LJIIIIZZ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJI(Aweme aweme) {
        return C114C.LIZLLL(6, aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final void LIZ(String str) {
        if (str == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logID: ");
        sb.append(str);
        sb.append(" 个人作品页下发私密作品");
        C114C.LJI(7, 5, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJIIJ(Aweme aweme, String str) {
        LJ(aweme, str);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final String replaceBrand(String str, Map<String, String> map) {
        return BrandService.INSTANCE.getString(str, map);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJIJ(Aweme aweme, String str) {
        if (aweme == null || TextUtils.isEmpty(str) || aweme.isProhibited() || !C21629519e6.LJJJJLL(aweme)) {
            return false;
        }
        return Intrinsics.areEqual(str, "creation_new_challenge_task_page");
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJ(Aweme aweme, String str) {
        if (aweme == null || TextUtils.isEmpty(str) || aweme.isProhibited() || !C21629519e6.LJJJJLL(aweme) || !C114G.LIZIZ.LJFF(str)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final void LJII(String str, List list) {
        if (!C112O.LIZJ.getDisableRecommendFeedCheck() && list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            int size = list.size();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((Aweme) it2.next()).getAuthorUid());
            }
            Map mapLIZJ = C114C.LIZJ(arrayList, C21019085e.LIZIZ("homepage_hot"));
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                boolean zLIZLLL = C114C.LIZLLL(5, aweme);
                boolean zLIZ = C114C.LIZ(aweme, "homepage_hot", mapLIZJ, zLIZLLL);
                if (zLIZLLL || zLIZ) {
                    it.remove();
                }
            }
            if (list.size() == 0) {
                C114C.LJFF(3, 2, "awe_privacy_filter", "logId:" + str + " originSize:" + size);
                return;
            }
            if (list.size() < size) {
                C114C.LJFF(3, 1, "awe_privacy_filter", "logId:" + str + " originSize:" + size + " 过滤后size:" + list.size());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final void LJIL(int i, int i2, String str) {
        C114C.LJI(i, i2, str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final void LJJI(InterfaceC1921550zzi interfaceC1921550zzi, String str, Function2 function2) {
        C114C.LIZIZ(interfaceC1921550zzi, str, function2);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r18, java.lang.String r19, java.util.List r20) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.service.PrivacyServiceImpl.LIZLLL(java.lang.String, java.lang.String, java.util.List):void");
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final void LJIIL(C1FTD trackInfo, Integer num, Integer num2, Integer num3, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        if (((Boolean) ReportWhenPanelPermissionDiffSwitch.LIZ.getValue()).booleanValue()) {
            if (str == null) {
                str = "";
            }
            Pair[] pairArr = new Pair[7];
            pairArr[0] = TuplesKt.to("panel_permission_type", String.valueOf(num));
            pairArr[1] = TuplesKt.to("permission_type", String.valueOf(num2));
            pairArr[2] = TuplesKt.to("shoot_way", str);
            pairArr[3] = TuplesKt.to("id", trackInfo.LIZIZ);
            pairArr[4] = TuplesKt.to("story_permission", String.valueOf(num3));
            if (trackInfo.LIZJ()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            pairArr[5] = TuplesKt.to("is_story", str2);
            pairArr[6] = TuplesKt.to("permission_tag", trackInfo.LIZIZ());
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            AwemePermissionMonitor.LIZ(trackInfo.LIZIZ, mapMutableMapOf);
            AwemePermissionMonitor.LIZJ("save_draft_permission_diff_with_panel", mapMutableMapOf);
        }
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final void LIZIZ(Triple<Integer, Integer, Boolean> originPermissionData, Triple<Integer, Integer, Boolean> latestPermissionData, boolean z, Pair<Boolean, Boolean> checkData, String str, String creationId, String checkStack, String scene) {
        Intrinsics.checkNotNullParameter(originPermissionData, "originPermissionData");
        Intrinsics.checkNotNullParameter(latestPermissionData, "latestPermissionData");
        Intrinsics.checkNotNullParameter(checkData, "checkData");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(checkStack, "checkStack");
        Intrinsics.checkNotNullParameter(scene, "scene");
        AwemePermissionMonitor.LIZLLL(originPermissionData, latestPermissionData, z, checkData, str, creationId, checkStack, scene);
    }
}
