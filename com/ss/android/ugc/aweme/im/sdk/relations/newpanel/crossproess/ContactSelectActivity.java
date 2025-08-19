package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.crossproess;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1752360vap;
import X.C1838840xqJ;
import X.C1838960xqV;
import X.C1840390xso;
import X.C1854550yFe;
import X.InterfaceC1838970xqW;
import X.InterfaceC383400Etr;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import Y.AOSubscribeS34S1000000_13;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.crossproess.ContactSelectActivity;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.crossproess.ContactSelectActivity$onCreate$enterParams$1$doSearch$2;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.ShareConfigRepo;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.event.CloseHalfChatEvent;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.EntranceParams;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.SearchHeightType;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class ContactSelectActivity extends BaseImSlideActivity {
    public static Callback<RelationPanelData> d;
    public static Function1<? super FragmentActivity, Unit> e;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "ContactSelectActivity";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        d = null;
        e = null;
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.new24.crossproess.ContactSelectActivity", "com_ss_android_ugc_aweme_im_sdk_relations_newpanel_crossproess_ContactSelectActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.rel.new24.crossproess.ContactSelectActivity", "com_ss_android_ugc_aweme_im_sdk_relations_newpanel_crossproess_ContactSelectActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseHalfEvent(CloseHalfChatEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intent intent = getIntent();
        if (intent != null && intent.getBooleanExtra("from_cross_process", false)) {
            finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ContactSelectActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (!supportFragmentManager.isStateSaved() && !supportFragmentManager.isDestroyed()) {
            Function1<? super FragmentActivity, Unit> function1 = e;
            if (function1 != null) {
                function1.invoke(this);
                e = null;
                return;
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final SharePackage sharePackage = (SharePackage) getIntent().getParcelableExtra("share_package");
            String stringExtra = getIntent().getStringExtra("enter_from");
            final String str = "";
            if (stringExtra == null) {
                stringExtra = "";
            }
            String stringExtra2 = getIntent().getStringExtra("enter_method");
            if (stringExtra2 != null) {
                str = stringExtra2;
            }
            boolean booleanExtra = getIntent().getBooleanExtra("no_self", false);
            ContactParams.Builder builder = new ContactParams.Builder();
            SearchParams.Builder builder2 = new SearchParams.Builder();
            builder2.searchHeightType(SearchHeightType.SHORT);
            builder2.LIZIZ = new InterfaceC383400Etr<IMContact>() { // from class: X.0Lqu
                public Disposable LIZ;

                @Override // X.InterfaceC383400Etr
                public final void LIZ(final String keyword, final Function3 searchCallback, List data) {
                    Intrinsics.checkNotNullParameter(keyword, "keyword");
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(searchCallback, "searchCallback");
                    this.LIZ = Observable.create(new AOSubscribeS34S1000000_13(keyword, 6)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS446S0100000_13((ContactSelectActivity$onCreate$enterParams$1$doSearch$2) new Function1<List<IMContact>, List<IMContact>>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.crossproess.ContactSelectActivity$onCreate$enterParams$1$doSearch$2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ List<IMContact> invoke(List<IMContact> list) {
                            List<IMContact> list2 = list;
                            Intrinsics.checkNotNullParameter(list2, "list");
                            return CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                        }
                    }, 28)).subscribe(new AConsumerS100S0100000_13((Function1) new Function1<List<IMContact>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.crossproess.ContactSelectActivity$onCreate$enterParams$1$doSearch$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<IMContact> list) {
                            searchCallback.invoke(keyword, list, null);
                            return Unit.INSTANCE;
                        }
                    }, 77), new AConsumerS100S0100000_13((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.crossproess.ContactSelectActivity$onCreate$enterParams$1$doSearch$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            searchCallback.invoke(keyword, null, th);
                            return Unit.INSTANCE;
                        }
                    }, 77));
                }
            };
            builder.LIZ.LJI = builder2.build();
            builder.LIZ.LJIIIIZZ = new EntranceParams(CollectionsKt__CollectionsKt.mutableListOf(C1838960xqV.LIZIZ(C1838840xqJ.LIZIZ.create(), null, null, null, false, null, 31)), null, false, 6, null);
            ListParams.Builder builder3 = new ListParams.Builder();
            builder3.showType(ShowType.SHORT);
            builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
            builder3.chatIconLocation("more_share");
            ContactSelectHelper.LIZ.getClass();
            RelationFilterParams relationFilterParams = ContactSelectHelper.LIZIZ;
            if (booleanExtra) {
                relationFilterParams.LJJI = true;
            }
            builder3.contactListConfig(ShareConfigRepo.LJI(relationFilterParams, false, false, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
            builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.crossproess.ContactSelectActivity$onCreate$enterParams$3
                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LIZJ(boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
                public void onPanelEvent(PanelEvent panelEvent) {
                    Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void onShow(BottomSheetDialog bottomSheetDialog) {
                    ICellInterceptorPanelEventListener.DefaultImpls.onShow(this, bottomSheetDialog);
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LIZ(DmtStatusView statusView) {
                    Intrinsics.checkNotNullParameter(statusView, "statusView");
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LJ(PanelEvent panelEvent) {
                    Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                    Bundle extras;
                    Object obj;
                    Bundle extras2;
                    Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                    int i = panelEventBeforeInterceptor.LIZ;
                    IMContact imContact = panelEventBeforeInterceptor.getImContact();
                    if (i == 6) {
                        booleanRef.element = true;
                        SharePackage sharePackage2 = panelEventBeforeInterceptor.LIZJ;
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        Aweme awemeExtractAwemeFromSharePackage = platformAbility.getShare().extractAwemeFromSharePackage(sharePackage2);
                        if (awemeExtractAwemeFromSharePackage == null) {
                            if (sharePackage2 != null && (extras2 = sharePackage2.getExtras()) != null) {
                                obj = extras2.get("item_id_string");
                            } else {
                                obj = null;
                            }
                            awemeExtractAwemeFromSharePackage = platformAbility.getAweme().getAwemeById((String) obj);
                        }
                        C1752360vap c1752360vap = C1752360vap.LIZ;
                        Intrinsics.checkNotNull(imContact);
                        final ContactSelectActivity contactSelectActivity = this;
                        C1752360vap.LIZ(c1752360vap, awemeExtractAwemeFromSharePackage, imContact, sharePackage2, contactSelectActivity, new IImShareCallback() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.crossproess.ContactSelectActivity$onCreate$enterParams$3$onClick$1
                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onContactSelect(IMContact iMContact) {
                                IImShareCallback.DefaultImpls.onContactSelect(this, iMContact);
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onShareResult(boolean z) {
                                IImShareCallback.DefaultImpls.onShareResult(this, z);
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public boolean onPreShare(SharePackage sharePackage3) {
                                return IImShareCallback.DefaultImpls.onPreShare(this, sharePackage3);
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onShareFailed(SharePackage sharePackage3) {
                                Intrinsics.checkNotNullParameter(sharePackage3, "sharePackage");
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onShareCancel(SharePackage sharePackage3) {
                                Intrinsics.checkNotNullParameter(sharePackage3, "sharePackage");
                                contactSelectActivity.finish();
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onChannelShare(String str2, SharePackage sharePackage3) {
                                IImShareCallback.DefaultImpls.onChannelShare(this, str2, sharePackage3);
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onDataNotReady(SharePackage sharePackage3, Function1<? super SharePackage, Unit> function12) {
                                IImShareCallback.DefaultImpls.onDataNotReady(this, sharePackage3, function12);
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onShareComplete(SharePackage sharePackage3, List<? extends IMContact> list) {
                                IImShareCallback.DefaultImpls.onShareComplete(this, sharePackage3, list);
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onShareStart(SharePackage sharePackage3, List<? extends IMContact> list) {
                                IImShareCallback.DefaultImpls.onShareStart(this, sharePackage3, list);
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onShareSuccessWithSingleUser(SharePackage sharePackage3, IMContact iMContact) {
                                IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage3, iMContact);
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onShareSuccess(SharePackage sharePackage3, boolean z) {
                                Intrinsics.checkNotNullParameter(sharePackage3, "sharePackage");
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onShareSuccessWithUser(SharePackage sharePackage3, List<? extends IMContact> contractList) {
                                Intrinsics.checkNotNullParameter(contractList, "contractList");
                                IImShareCallback.DefaultImpls.onShareSuccessWithUser(this, sharePackage3, contractList);
                                contactSelectActivity.finish();
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onDismiss(Long l, SharePackage sharePackage3, Context context) {
                                IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage3, context);
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onPanelHeadClick(boolean z, IMContact iMContact, String str2) {
                                IImShareCallback.DefaultImpls.onPanelHeadClick(this, z, iMContact, str2);
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage3) {
                                IImShareCallback.DefaultImpls.onSendMessageSuccess(this, conversation, message, sharePackage3);
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onShareFailedWithUser(SharePackage sharePackage3, List<? extends IMContact> list, IMError iMError) {
                                IImShareCallback.DefaultImpls.onShareFailedWithUser(this, sharePackage3, list, iMError);
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage3) {
                                IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage3);
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onChannelShare(String str2, boolean z, SharePackage sharePackage3, Context context) {
                                IImShareCallback.DefaultImpls.onChannelShare(this, str2, z, sharePackage3, context);
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onDismiss(Long l, SharePackage sharePackage3, Context context, Bundle bundle2) {
                                IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage3, context, bundle2);
                            }
                        }, null, null, null, null, null, 992);
                        if (Intrinsics.areEqual(str, "edit_share_btn_more") && sharePackage2 != null && (extras = sharePackage2.getExtras()) != null) {
                            extras.putString("im_share_enter_method", "edit_share_btn_more");
                        }
                        if (bottomSheetDialog != null) {
                            bottomSheetDialog.dismiss();
                        }
                        return true;
                    }
                    new C1854550yFe();
                    C1854550yFe.LLILZIL(sharePackage, imContact, false, false, "chat_list", "share_panel_more_real_share");
                    return false;
                }
            });
            builder.LIZIZ(builder3.build());
            IContactSelectFragmentDismissListener iContactSelectFragmentDismissListener = new IContactSelectFragmentDismissListener() { // from class: X.0xrc
                @Override // com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener
                public final void LIZ(RelationPanelData relationPanelData, List<? extends IMContact> chooseModeBtnClickList, List<? extends IMContact> chooseModeSelectedList, C1840810xtU contactUIData) {
                    Intrinsics.checkNotNullParameter(relationPanelData, "relationPanelData");
                    Intrinsics.checkNotNullParameter(chooseModeBtnClickList, "chooseModeBtnClickList");
                    Intrinsics.checkNotNullParameter(chooseModeSelectedList, "chooseModeSelectedList");
                    Intrinsics.checkNotNullParameter(contactUIData, "contactUIData");
                    Callback<RelationPanelData> callback = ContactSelectActivity.d;
                    if (callback != null) {
                        callback.run(relationPanelData);
                    }
                    if (!booleanRef.element) {
                        this.finish();
                    }
                }
            };
            ContactParams contactParams = builder.LIZ;
            contactParams.LJIILIIL = iContactSelectFragmentDismissListener;
            contactParams.LJIIZILJ = sharePackage;
            builder.LIZJ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", stringExtra), TuplesKt.to("enter_method", str)));
            ContactParams contactParamsBuild = builder.build();
            int i = ContactSelectFragment.L1;
            C1840390xso.LIZ(this, contactParamsBuild);
            return;
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ContactSelectActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
