package com.ss.android.ugc.aweme.album.widget;

import X.C0GFA;
import X.C0GOI;
import X.C0GOK;
import X.C0GSS;
import X.C0GT2;
import X.C0XNL;
import X.C1306604xB;
import X.C417570GIu;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerView;
import com.ss.android.ugc.aweme.property.LoraMultiPortraitConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.widget.ShapedRemoteImageView;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS114S0101000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes2.dex */
public final class AIGCPortraitTopBannerView extends FrameLayout {
    public final Activity a;
    public final ShapedRemoteImageView b;
    public final View c;
    public final ImageView d;
    public final ImageView e;
    public final ImageView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final MutableLiveData<AIGCPortraitTopBannerUiState> j;
    public AvAlbumModel k;
    public AiPortraitModelStruct l;

    /* renamed from: m, reason: collision with root package name */
    public AiPortraitModelListResponse f8597m;
    public final C0GSS n;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBus.getDefault().unregister(this);
    }

    public final void LJFF() {
        LIZJ("album_role_choose_use_click");
        Activity activity = this.a;
        if (activity != null) {
            Intent intent = new Intent();
            AiPortraitModelStruct aiPortraitModelStruct = this.l;
            if (!(aiPortraitModelStruct instanceof Parcelable)) {
                aiPortraitModelStruct = null;
            }
            intent.putExtra("ai_creation_lora_portrait_used_from_album_banner", (Parcelable) aiPortraitModelStruct);
            activity.setResult(204, intent);
        }
        Activity activity2 = this.a;
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public final void LIZLLL() {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//tools/ai_creation/lora/multi/portrait/switch");
        smartRouteBuildRoute.withParam("force_dark", false);
        AvAlbumModel avAlbumModel = this.k;
        ShortVideoContext shortVideoContext = null;
        if (avAlbumModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avAlbumModel");
            avAlbumModel = null;
        }
        smartRouteBuildRoute.withParam("enter_from", avAlbumModel.d);
        AvAlbumModel avAlbumModel2 = this.k;
        if (avAlbumModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avAlbumModel");
            avAlbumModel2 = null;
        }
        smartRouteBuildRoute.withParam("shoot_way", avAlbumModel2.c);
        smartRouteBuildRoute.withParam("ai_entrance", "album_change_role");
        AiPortraitModelListResponse aiPortraitModelListResponse = this.f8597m;
        if (!(aiPortraitModelListResponse instanceof Parcelable)) {
            aiPortraitModelListResponse = null;
        }
        smartRouteBuildRoute.withParam("ai_creation_multi_lora_portrait_data", (Parcelable) aiPortraitModelListResponse);
        AvAlbumModel avAlbumModel3 = this.k;
        if (avAlbumModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avAlbumModel");
            avAlbumModel3 = null;
        }
        ShortVideoContext shortVideoContext2 = avAlbumModel3.b;
        if (shortVideoContext2 instanceof Parcelable) {
            shortVideoContext = shortVideoContext2;
        }
        smartRouteBuildRoute.withParam("key_short_video_context", shortVideoContext);
        smartRouteBuildRoute.open();
    }

    public final void LIZIZ() {
        String aiType;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//tools/ai_creation/add/lora");
        AvAlbumModel avAlbumModel = this.k;
        AvAlbumModel avAlbumModel2 = null;
        if (avAlbumModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avAlbumModel");
            avAlbumModel = null;
        }
        smartRouteBuildRoute.withParam("enter_from", avAlbumModel.d);
        smartRouteBuildRoute.withParam("ai_entrance", "album_create");
        AvAlbumModel avAlbumModel3 = this.k;
        if (avAlbumModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avAlbumModel");
            avAlbumModel3 = null;
        }
        AICreationModel aICreationModel = avAlbumModel3.R4;
        String str = "";
        if (aICreationModel == null || (aiType = aICreationModel.getAiType()) == null) {
            aiType = "";
        }
        smartRouteBuildRoute.withParam("aigc_type", aiType);
        AvAlbumModel avAlbumModel4 = this.k;
        if (avAlbumModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avAlbumModel");
            avAlbumModel4 = null;
        }
        String str2 = avAlbumModel4.c;
        if (str2 != null) {
            str = str2;
        }
        AvAlbumModel avAlbumModel5 = this.k;
        if (avAlbumModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avAlbumModel");
        } else {
            avAlbumModel2 = avAlbumModel5;
        }
        smartRouteBuildRoute.withParam("create_portrait_only_data", new AICreationLoraCreatePortraitOnly(false, str, avAlbumModel2.d, (String) null, (String) null, (IAIGCLoraService.Business) null, 120));
        smartRouteBuildRoute.withParam("lora_custom_params", new AICreationLoraCustomBusinessParams(null, null, null, false, false, null, null, false, null, this.f8597m, null, null, null, 7556));
        smartRouteBuildRoute.withParam("ai_role_enter_method", "create_role_more");
        smartRouteBuildRoute.open();
    }

    public final void LIZJ(String str) {
        AIGCPortraitTopBannerUiState value = this.j.getValue();
        int i = -1;
        if (value != null) {
            int i2 = C0GT2.LIZ[value.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        i = 1;
                    }
                } else {
                    i = 2;
                }
            } else {
                i = 0;
            }
        }
        CreativeMonitorExperiment.LJII(str, new ALambdaS114S0101000_9(this, i, 2));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0GOK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C0GOI) {
            LJ(((C0GOI) event).LIZIZ, null);
            LJFF();
        } else {
            if (!(event instanceof C417570GIu)) {
                return;
            }
            AiPortraitModelListResponse aiPortraitModelListResponse = ((C417570GIu) event).LIZIZ;
            this.f8597m = aiPortraitModelListResponse;
            LJ(null, aiPortraitModelListResponse);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.w.AIGCPortraitTopBannerView", "com_ss_android_ugc_aweme_album_widget_AIGCPortraitTopBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCPortraitTopBannerView(FragmentActivity context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = new MutableLiveData<>(AIGCPortraitTopBannerUiState.ADD_PORTRAIT);
        this.n = LoraMultiPortraitConfig.LIZ();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0227, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.adn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.adq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ShapedRemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.adp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ads);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.adt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.adl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ado);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.adm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.a = context instanceof Activity ? context : null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0061, code lost:
    
        if (r2 == null) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r6, com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse r7) {
        /*
            r5 = this;
            if (r6 != 0) goto L5
            if (r7 != 0) goto L5
            return
        L5:
            r4 = 0
            if (r6 == 0) goto L2c
            r5.l = r6
        La:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = r5.l
            if (r0 == 0) goto L16
            int r0 = r0.getTaskStatusImpl()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L16:
            com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum r0 = com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum.AiPortraitFinished
            int r1 = r0.getValue()
            if (r4 == 0) goto L76
            int r0 = r4.intValue()
            if (r0 != r1) goto L76
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerUiState> r1 = r5.j
            com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerUiState r0 = com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerUiState.SHOW_PORTRAIT
            r1.setValue(r0)
            return
        L2c:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = r5.l
            if (r0 == 0) goto L63
            if (r7 == 0) goto L74
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct r0 = r7.getModelInfoImpl()
            if (r0 == 0) goto L65
            java.util.List r0 = r0.getModelListImpl()
            if (r0 == 0) goto L65
            java.util.Iterator r3 = r0.iterator()
        L42:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r0
            java.lang.String r1 = r0.getModeIdImpl()
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = r5.l
            if (r0 == 0) goto L72
            java.lang.String r0 = r0.getModeIdImpl()
        L5b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L42
            if (r2 != 0) goto La
        L63:
            if (r7 == 0) goto L74
        L65:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = X.C0GHO.LJ(r7)
            if (r0 != 0) goto L6f
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = X.C0GHO.LIZIZ(r7)
        L6f:
            r5.l = r0
            goto La
        L72:
            r0 = r4
            goto L5b
        L74:
            r0 = r4
            goto L6f
        L76:
            com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum r0 = com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum.AiPortraitRunning
            int r1 = r0.getValue()
            if (r4 == 0) goto L8c
            int r0 = r4.intValue()
            if (r0 != r1) goto L8c
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerUiState> r1 = r5.j
            com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerUiState r0 = com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerUiState.SHOW_PORTRAIT_LOADING
            r1.setValue(r0)
            return
        L8c:
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerUiState> r1 = r5.j
            com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerUiState r0 = com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerUiState.ADD_PORTRAIT
            r1.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerView.LJ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct, com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse):void");
    }

    public final void LIZ(LifecycleOwner lifecycleOwner, AiPortraitModelListResponse aiPortraitModelListResponse, AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        this.k = avAlbumModel;
        EventBus.getDefault().register(this);
        this.j.observe(lifecycleOwner, new C1306604xB(new ALambdaS893S0100000_9(this, 98)));
        LJ(null, aiPortraitModelListResponse);
        this.f8597m = aiPortraitModelListResponse;
        if (aiPortraitModelListResponse == null) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationService().loadLoraMultiPortraitDataList("album_ai_portrait_top_banner", new C0GFA() { // from class: X.0GT4
                @Override // X.C0GFA
                public final void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
                }

                @Override // X.C0GFA
                public final void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse2) {
                }

                @Override // X.C0GFA
                public final void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse2) {
                }

                @Override // X.C0GFA
                public final void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    AIGCPortraitTopBannerView aIGCPortraitTopBannerView = this.LIZ;
                    aIGCPortraitTopBannerView.f8597m = data;
                    aIGCPortraitTopBannerView.LJ(null, data);
                }
            });
        }
        LIZJ("album_role_choose_entrance_show");
    }
}
