package com.ss.android.ugc.aweme.commercialize.xigua.xgvideo;

import X.AbstractC1533550ptu;
import X.C1572290quO;
import X.InterfaceC1559290qZQ;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.lynx.lynx_adapter.annotation.LynxPropWrapper;
import com.bytedance.ies.lynx.lynx_adapter.annotation.LynxUIMethodWrapper;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.videoshop.command.BaseLayerCommand;
import com.ss.android.videoshop.layer.playspeed.PlaySpeedLayer;
import com.ss.android.videoshop.layer.toolbar.ToolbarLayer;
import com.ss.android.videoshop.mediaview.LayerHostMediaLayout;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import java.util.List;
import kotlin.jvm.internal.ALambdaS1028S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class UILynxXGVideoView extends AbstractC1533550ptu<LynxXGVideoView> {
    public String LJFF;
    public ReadableMapWrapper LJI;

    @Override // X.AbstractC1533550ptu, com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final void onDetach() {
        getMInnerView().C = true;
    }

    @Override // X.AbstractC1533550ptu, com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final void onAttach() {
        LynxXGVideoView mInnerView = getMInnerView();
        if (mInnerView.n) {
            RemoteImageView remoteImageView = mInnerView.w;
            if (remoteImageView != null) {
                remoteImageView.setImageURI(mInnerView.g);
            }
            mInnerView.LJFF(true);
            mInnerView.n = false;
        }
        if (this.LJI != null) {
            setControl(this.LJFF);
            this.LJFF = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UILynxXGVideoView(C1572290quO context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @LynxPropWrapper(name = "biz_custom")
    public final void setBizCustom(ReadableMapWrapper map) {
        Intrinsics.checkNotNullParameter(map, "map");
        getMInnerView().setBizCustomMap(map);
    }

    @LynxPropWrapper(name = "custom_player")
    public final void setCustomPlayer(ReadableMapWrapper map) {
        Intrinsics.checkNotNullParameter(map, "map");
        getMInnerView().setCustomPlayerMap(map);
    }

    @LynxPropWrapper(name = "other_info")
    public final void setOtherInfo(ReadableMapWrapper map) {
        Intrinsics.checkNotNullParameter(map, "map");
        getMInnerView().setOtherInfoMap(map);
    }

    @Override // X.AbstractC1533550ptu, com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final LynxXGVideoView createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof Activity)) {
            context = ActivityStack.getValidTopActivity();
        }
        Intrinsics.checkNotNull(context);
        LynxXGVideoView lynxXGVideoView = new LynxXGVideoView(context);
        lynxXGVideoView.setStateChangeReporter(new ALambdaS1028S0100000_44(this, 0));
        return lynxXGVideoView;
    }

    @LynxPropWrapper(name = "basic_play_info")
    public final void setBasicPlayInfo(ReadableMapWrapper map) {
        Intrinsics.checkNotNullParameter(map, "map");
        getMInnerView().setBasicPlayInfoMap(map);
        this.LJI = map;
    }

    @LynxUIMethodWrapper
    public final void getCurrentPosition(InterfaceC1559290qZQ interfaceC1559290qZQ) {
        int progress = getMInnerView().getProgress();
        if (interfaceC1559290qZQ != null) {
            interfaceC1559290qZQ.invoke(0, Integer.valueOf(progress));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @LynxPropWrapper(name = "__control")
    public final void setControl(String str) {
        List listSplit$default;
        Integer intOrNull;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this.LJI == null) {
            this.LJFF = str;
        }
        if (str != null && !TextUtils.isEmpty(str) && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_*_"}, false, 0, 6, (Object) null)) != null && listSplit$default.size() == 3 && 1 != 0) {
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_*_"}, false, 0, 6, (Object) null);
            String str2 = (String) listSplit$default2.get(0);
            switch (str2.hashCode()) {
                case -1879513255:
                    if (str2.equals("exitfullscreen")) {
                        getMInnerView().getMSimpleMediaView().exitFullScreen();
                        break;
                    }
                    break;
                case -619198582:
                    if (str2.equals("requestfullscreen")) {
                        LynxXGVideoView mInnerView = getMInnerView();
                        mInnerView.getMSimpleMediaView().enterFullScreen();
                        SimpleMediaView mSimpleMediaView = mInnerView.getMSimpleMediaView();
                        mSimpleMediaView.addLayers(new ToolbarLayer());
                        mSimpleMediaView.addLayers(new PlaySpeedLayer());
                        break;
                    }
                    break;
                case -318476791:
                    if (str2.equals("preload")) {
                        getMInnerView().getClass();
                        break;
                    }
                    break;
                case 3443508:
                    if (str2.equals("play")) {
                        try {
                            jSONObject2 = new JSONObject((String) listSplit$default2.get(1));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.xi.xgv.uil", "secon10", "java/lang/Exception", ProfileManager.VERSION);
                            jSONObject2 = new JSONObject();
                        }
                        if (jSONObject2.has("auto_play") && JSONObjectProtectorUtils.getBoolean(jSONObject2, "auto_play")) {
                            LynxXGVideoView mInnerView2 = getMInnerView();
                            if (mInnerView2.LIZIZ()) {
                                mInnerView2.p.sendEmptyMessageDelayed(1, 1500L);
                                mInnerView2.LIZ(null);
                                break;
                            }
                        } else {
                            getMInnerView().LIZ(null);
                            break;
                        }
                    }
                    break;
                case 3526264:
                    if (str2.equals("seek")) {
                        try {
                            jSONObject = new JSONObject((String) listSplit$default2.get(1));
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.xi.xgv.uil", "secon10", "java/lang/Exception", ProfileManager.VERSION);
                            jSONObject = new JSONObject();
                        }
                        getMInnerView().getMSimpleMediaView().seekTo(jSONObject.optLong("position", 0L));
                        break;
                    }
                    break;
                case 106440182:
                    if (str2.equals("pause")) {
                        getMInnerView().getMSimpleMediaView().pause();
                        break;
                    }
                    break;
                case 250278648:
                    if (str2.equals("change_speed") && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default2.get(1))) != null) {
                        float fIntValue = intOrNull.intValue() / 100.0f;
                        LayerHostMediaLayout layerHostMediaLayout = getMInnerView().getMSimpleMediaView().getLayerHostMediaLayout();
                        if (layerHostMediaLayout != null) {
                            layerHostMediaLayout.LIZJ(new BaseLayerCommand(217, Float.valueOf(fIntValue)));
                            break;
                        }
                    }
                    break;
            }
        }
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final View createView(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createView(context);
    }
}
