package com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.lynx;

import X.C2350191GsQ;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.IBdpHostMiniGameViewService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class MiniGameViewLynxUI extends LynxUI<FrameLayout> {
    public final String a;
    public C2350191GsQ b;
    public final LynxMiniGameViewNGStatusListener c;
    public boolean d;
    public String e;
    public int f;

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        super.destroy();
        BdpLogger.i(this.a, "destroy");
        this.c.LIZIZ = false;
        C2350191GsQ c2350191GsQ = this.b;
        if (c2350191GsQ != null) {
            c2350191GsQ.LIZIZ();
        }
        this.b = null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        if (context == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @LynxProp(name = "playTime")
    public final void setPlayTime(int i) {
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayTime duration = ");
        sb.append(i);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        this.f = i;
    }

    @LynxProp(defaultBoolean = false, name = "muted")
    public final void setMuted(boolean z) {
        IBdpAppInstance iBdpAppInstance;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMuted muted = ");
        sb.append(z);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        C2350191GsQ c2350191GsQ = this.b;
        if (c2350191GsQ != null && (iBdpAppInstance = c2350191GsQ.d) != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_mute", z);
            iBdpAppInstance.executeCommand("command_game_audio_mute", bundle);
        }
    }

    @LynxProp(name = "playStatus")
    public final void setPlayStatus(String str) {
        C2350191GsQ c2350191GsQ;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayStatus playStatus = ");
        sb.append(str);
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(str, "resume")) {
            C2350191GsQ c2350191GsQ2 = this.b;
            if (c2350191GsQ2 != null) {
                c2350191GsQ2.LIZJ();
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "pause") || (c2350191GsQ = this.b) == null) {
            return;
        }
        c2350191GsQ.LIZ();
    }

    @LynxProp(name = "src")
    public final void setSrc(String str) {
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSrc src = ");
        sb.append(str);
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        if (this.e != null) {
            return;
        }
        this.e = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameViewLynxUI(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "MiniGameViewLynxUI";
        LynxMiniGameViewNGStatusListener lynxMiniGameViewNGStatusListener = new LynxMiniGameViewNGStatusListener(this);
        this.c = lynxMiniGameViewNGStatusListener;
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.b = new C2350191GsQ(context2, lynxMiniGameViewNGStatusListener);
        FrameLayout view = getView();
        if (view != null) {
            C2350191GsQ c2350191GsQ = this.b;
            if (c2350191GsQ != null) {
                c2350191GsQ.getView();
            } else {
                c2350191GsQ = null;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            view.addView(c2350191GsQ, layoutParams);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void afterPropsUpdated(StylesDiffMap stylesDiffMap) throws JSONException {
        String customField;
        FragmentActivity fragmentActivity;
        String schema;
        super.afterPropsUpdated(stylesDiffMap);
        if (!this.d && this.e != null) {
            this.d = true;
            C2350191GsQ c2350191GsQ = this.b;
            if (c2350191GsQ != null) {
                c2350191GsQ.setPlayTime(this.f);
            }
            SchemaInfo.Builder builder = new SchemaInfo.Builder(this.e);
            SchemaInfo.Companion companion = SchemaInfo.Companion;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("show_loading_page", false);
            jSONObject2.put("capsule_button_type", 0);
            jSONObject.put("view_mode_config", jSONObject2);
            builder.customField("launch_config", companion.toEscapeString(jSONObject));
            SchemaInfo schemaInfoBuild = builder.build();
            String str = "";
            if (schemaInfoBuild == null || (customField = schemaInfoBuild.getCustomField("from_mp_id")) == null) {
                customField = "";
            }
            final C2350191GsQ c2350191GsQ2 = this.b;
            if (c2350191GsQ2 != null) {
                if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
                    str = schema;
                }
                IBdpAppInstance iBdpAppInstance = c2350191GsQ2.d;
                if (iBdpAppInstance != null) {
                    iBdpAppInstance.finish();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c2350191GsQ2);
                }
                Context context = c2350191GsQ2.a;
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                c2350191GsQ2.c = new BdpAppContainer(c2350191GsQ2, fragmentActivity);
                IBdpHostMiniGameViewService iBdpHostMiniGameViewService = (IBdpHostMiniGameViewService) BdpManager.getInst().getService(IBdpHostMiniGameViewService.class);
                Context context2 = c2350191GsQ2.a;
                BdpAppContainer bdpAppContainer = c2350191GsQ2.c;
                Intrinsics.checkNotNull(bdpAppContainer);
                iBdpHostMiniGameViewService.launchMiniGameView(context2, str, bdpAppContainer, "lynx", customField, new AbsBdpAppStatusListener() { // from class: X.1GsV
                    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                    public final void onAppCreate(IBdpAppInstance instance) {
                        Intrinsics.checkNotNullParameter(instance, "instance");
                        super.onAppCreate(instance);
                        c2350191GsQ2.setGameInstance(instance);
                    }

                    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                    public final void onLaunchProgress(int i) {
                        super.onLaunchProgress(i);
                        c2350191GsQ2.getListener().LIZIZ(i);
                    }

                    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                    public final void onLaunchFinish(int i, String msg, Bundle bundle) {
                        String schema2;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        super.onLaunchFinish(i, msg, bundle);
                        if (i != 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("load game fail code: ");
                            sb.append(i);
                            sb.append(" msg: ");
                            sb.append(msg);
                            BdpLogger.e("MiniGameViewWrapper", StringBuilderCache.release(sb));
                        } else {
                            final C2350191GsQ c2350191GsQ3 = c2350191GsQ2;
                            c2350191GsQ3.getClass();
                            SchemaInfo.Companion companion2 = SchemaInfo.Companion;
                            IBdpAppInstance iBdpAppInstance2 = c2350191GsQ3.d;
                            if (iBdpAppInstance2 != null) {
                                schema2 = iBdpAppInstance2.getSchema();
                            } else {
                                schema2 = null;
                            }
                            SchemaInfo schemaInfo = companion2.parse(schema2);
                            if (schemaInfo != null && schemaInfo.getTechType() == 30) {
                                CountDownTimer countDownTimer = new CountDownTimer(c2350191GsQ3.f * 1000, 1000L, new CountDownTimer.CountDownTimerListener() { // from class: X.1GsW
                                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                    public final void onTick(long j) {
                                    }

                                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                    public final void onFinish() {
                                        c2350191GsQ3.getGameSnapshot();
                                    }

                                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                    public final void onStart() {
                                        BdpLogger.i("MiniGameViewWrapper", "startPlayableTimer");
                                    }
                                });
                                c2350191GsQ3.g = countDownTimer;
                                countDownTimer.start();
                            }
                        }
                        c2350191GsQ2.getListener().LIZJ(i, msg);
                    }
                });
            }
        }
    }
}
