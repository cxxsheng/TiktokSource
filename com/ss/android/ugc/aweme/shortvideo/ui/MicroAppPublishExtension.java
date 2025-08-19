package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C16Z7;
import X.C20837016Yz;
import X.C512050Jvs;
import Y.ACListenerS39S0300000_42;
import Y.AObjectS93S0200000_42;
import Y.AObserverS271S0100000_42;
import android.content.Context;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.MicroAppPublishModel;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MicroAppPublishExtension extends AbsAVPublishAnchorMobCommonExtension<MicroAppPublishModel> {
    public C16Z7 b;
    public AnchorPublishStruct c;
    public boolean d;
    public MicroAppModel e;
    public boolean f;
    public AVPublishContentType h;
    public final String a = "change_page";
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 583));

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "MicroAppPublishExtension";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onResume() {
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final Object provideExtensionData() {
        return new MicroAppPublishModel();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        int i;
        boolean z;
        boolean zShouldShowAnchorExtension = shouldShowAnchorExtension();
        getExtensionMisc().getExtensionDataRepo().getMicroAppExtension().setValue(Boolean.valueOf(zShouldShowAnchorExtension));
        C16Z7 c16z7 = this.b;
        Integer numValueOf = null;
        if (c16z7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z7 = null;
        }
        if (zShouldShowAnchorExtension) {
            i = 0;
            if (getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().getValue() != null) {
                z = true;
            } else {
                z = false;
            }
            AnchorPublishStruct anchorPublishStruct = this.c;
            if (anchorPublishStruct != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct.getType());
            }
            AbsAVPublishAnchorMobCommonExtension.mobShow$default(this, z, numValueOf, false, null, 12, null);
        } else {
            i = 8;
        }
        c16z7.setVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isPublishAnchorsPolymerizeV1Open(this.h) && !C20837016Yz.LJ(getExtensionMisc()) && !C20837016Yz.LIZLLL(getExtensionMisc()) && !C20837016Yz.LIZJ(getExtensionMisc()) && ((List) this.g.getValue()).size() == 1) {
            List list = (List) this.g.getValue();
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((AnchorPublishStruct) it.next()).getType() == AnchorBusinessType.MICRO_APP.getTYPE()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void LIZ(ExtensionMisc extensionMisc) {
        C20837016Yz.LIZ(extensionMisc);
        C16Z7 c16z7 = this.b;
        if (c16z7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z7 = null;
        }
        c16z7.LJI();
        LIZIZ(true);
        MutableLiveData<Boolean> locationState = extensionMisc.getExtensionDataRepo().getLocationState();
        Boolean bool = Boolean.TRUE;
        locationState.setValue(bool);
        extensionMisc.getExtensionDataRepo().getEnterpriseMarketingToolState().setValue(bool);
        extensionMisc.getExtensionDataRepo().getLinkState().setValue(bool);
        extensionMisc.getExtensionDataRepo().getUpdateAnchor().setValue(null);
        extensionMisc.getExtensionDataRepo().getRemoveStarAtlasTag().invoke();
    }

    public final void LIZIZ(boolean z) {
        C16Z7 c16z7 = this.b;
        String string = null;
        if (c16z7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z7 = null;
        }
        if (z) {
            c16z7.setAlpha(1.0f);
            c16z7.setEnable(true);
            TextView titleText = c16z7.getTitleText();
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) c16z7.getTitleText().getText());
            Context context = c16z7.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f112353);
            }
            sb.append(string);
            titleText.setContentDescription(StringBuilderCache.release(sb));
            c16z7.getLeftDrawableView().setEnabled(true);
            return;
        }
        c16z7.setAlpha(0.5f);
        c16z7.setEnable(false);
        TextView titleText2 = c16z7.getTitleText();
        Context context2 = c16z7.getContext();
        if (context2 != null) {
            string = context2.getString(R.string.__res_0x7f112383);
        }
        titleText2.setContentDescription(string);
        c16z7.getLeftDrawableView().setEnabled(false);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreate(AVPublishExtensionComponent component, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        boolean z;
        C16Z7 c16z7;
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.onCreate(component, uiContainer, bundle, contentType, publishOutput, extensionMisc, callback);
        if (contentType != AVPublishContentType.Image && contentType != AVPublishContentType.Photo && contentType != AVPublishContentType.SLIDES) {
            z = false;
        } else {
            z = true;
        }
        this.f = z;
        setExtensionMisc(extensionMisc);
        this.h = contentType;
        Iterator it = ((List) this.g.getValue()).iterator();
        while (true) {
            c16z7 = null;
            if (it.hasNext()) {
                next = it.next();
                AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) next;
                if (anchorPublishStruct.getType() == AnchorBusinessType.MICRO_APP.getTYPE() || anchorPublishStruct.getType() == AnchorBusinessType.IDOL.getTYPE()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.c = (AnchorPublishStruct) next;
        LinearLayout extensionWidgetContainer = uiContainer.getExtensionWidgetContainer();
        Intrinsics.checkNotNull(extensionWidgetContainer);
        C16Z7 c16z72 = new C16Z7(extensionWidgetContainer.getContext());
        extensionWidgetContainer.addView(c16z72, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(extensionWidgetContainer.getContext(), 52.0f)));
        c16z72.setGravity(16);
        c16z72.setOrientation(0);
        c16z72.setVisibility(8);
        c16z72.LJII(this.c);
        this.b = c16z72;
        extensionMisc.getExtensionDataRepo().getUpdateAnchor().LIZ(component, new AObjectS93S0200000_42(this, extensionMisc, 13));
        ExtensionDataRepo extensionDataRepo = extensionMisc.getExtensionDataRepo();
        extensionDataRepo.getAnchorState().observe(component, new C512050Jvs(new ALambdaS515S0200000_42(extensionDataRepo, this, 92)));
        extensionDataRepo.getAnchorForceDisable().observe(component, new C512050Jvs(new ALambdaS926S0100000_42(this, 492)));
        refreshAnchorShow();
        if (shouldShowAnchorExtension() && extensionMisc.getExtensionDataRepo().getUpdateAnchor().getValue() == null) {
            AnchorPublishStruct anchorPublishStruct2 = this.c;
            if (anchorPublishStruct2 != null && anchorPublishStruct2.getType() == AnchorBusinessType.MICRO_GAME.getTYPE()) {
                str = "micro_game";
            } else {
                str = "micro_app";
            }
            C16Z7 c16z73 = this.b;
            if (c16z73 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z73 = null;
            }
            if (c16z73.q) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("_param_for_special", str);
                linkedHashMap.put("source", "common");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_video_publish_page_show", linkedHashMap, "com.ss.android.ugc.aweme.shortvideo.ui.MicroAppPublishExtension", "com.ss.android.ugc.aweme.shortvideo.ui.MicroAppPublishExtension", "reportMpVideoPublishPageShow", "(Ljava/lang/String;)V", "0");
            }
        }
        AnchorPublishStruct anchorPublishStruct3 = this.c;
        if (anchorPublishStruct3 != null) {
            C16Z7 c16z74 = this.b;
            if (c16z74 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z7 = c16z74;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c16z7, new ACListenerS39S0300000_42(anchorPublishStruct3, this, extensionMisc, 7));
        }
        extensionMisc.getExtensionDataRepo().getAnchorListChange().observe(component, new AObserverS271S0100000_42(this, 49));
    }
}
