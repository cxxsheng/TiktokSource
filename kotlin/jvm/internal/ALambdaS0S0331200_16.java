package kotlin.jvm.internal;

import X.C683960QlT;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitorAddParamHelperKt;
import com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter;
import com.ss.android.ugc.aweme.sticker.model.PropInfoData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS0S0331200_16 extends Lambda implements Function1 {
    public final int $t;
    public int i6;
    public long j7;
    public long j8;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;
    public boolean z4;
    public boolean z5;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0331200_16 aLambdaS0S0331200_16, Object obj) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("prop_id", ((Effect) aLambdaS0S0331200_16.l0).getEffectId());
        PerfStepMonitorAddParamHelperKt.LIZIZ(path, ((RecordStickerEntrancePresenter) aLambdaS0S0331200_16.l2).LIZIZ);
        path.param("is_success", aLambdaS0S0331200_16.z5);
        path.param("is_gif", aLambdaS0S0331200_16.z3);
        path.param("use_cache", aLambdaS0S0331200_16.z4);
        path.param("show_image_origin", aLambdaS0S0331200_16.i6);
        path.param("click_record_time", C683960QlT.LIZIZ);
        Long panelInfoInvokeTime1 = ((PropInfoData) aLambdaS0S0331200_16.l1).getPanelInfoInvokeTime1();
        long jLongValue7 = -1;
        if (panelInfoInvokeTime1 != null) {
            jLongValue = panelInfoInvokeTime1.longValue();
        } else {
            jLongValue = -1;
        }
        path.param("start_fetch_panel_info_time", jLongValue);
        Long receivePanelInfoTime3 = ((PropInfoData) aLambdaS0S0331200_16.l1).getReceivePanelInfoTime3();
        if (receivePanelInfoTime3 != null) {
            jLongValue2 = receivePanelInfoTime3.longValue();
        } else {
            jLongValue2 = -1;
        }
        path.param("finish_fetch_panel_info_time", jLongValue2);
        path.param("icon_bind_image_time", aLambdaS0S0331200_16.j7);
        path.param("icon_show_time", aLambdaS0S0331200_16.j8);
        Long panelInfoInvokeTime12 = ((PropInfoData) aLambdaS0S0331200_16.l1).getPanelInfoInvokeTime1();
        if (panelInfoInvokeTime12 != null) {
            jLongValue3 = panelInfoInvokeTime12.longValue();
        } else {
            jLongValue3 = -1;
        }
        path.param("panel_info_invoke_time1", jLongValue3);
        Long panelInfoInvokeTime = ((PropInfoData) aLambdaS0S0331200_16.l1).getPanelInfoInvokeTime();
        if (panelInfoInvokeTime != null) {
            jLongValue4 = panelInfoInvokeTime.longValue();
        } else {
            jLongValue4 = -1;
        }
        path.param("panel_info_invoke_time", jLongValue4);
        Long receivePanelInfoTime1 = ((PropInfoData) aLambdaS0S0331200_16.l1).getReceivePanelInfoTime1();
        if (receivePanelInfoTime1 != null) {
            jLongValue5 = receivePanelInfoTime1.longValue();
        } else {
            jLongValue5 = -1;
        }
        path.param("receive_panel_info_time1", jLongValue5);
        Long receivePanelInfoTime = ((PropInfoData) aLambdaS0S0331200_16.l1).getReceivePanelInfoTime();
        if (receivePanelInfoTime != null) {
            jLongValue6 = receivePanelInfoTime.longValue();
        } else {
            jLongValue6 = -1;
        }
        path.param("receive_panel_info_time", jLongValue6);
        Long setStickerTime = ((PropInfoData) aLambdaS0S0331200_16.l1).getSetStickerTime();
        if (setStickerTime != null) {
            jLongValue7 = setStickerTime.longValue();
        }
        path.param("set_sticker_duration", jLongValue7);
        path.step("icon_show", Long.valueOf(aLambdaS0S0331200_16.j8));
        path.pathEndWait("first_do_frame_end");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0331200_16 aLambdaS0S0331200_16, Object obj) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("prop_id", ((Effect) aLambdaS0S0331200_16.l0).getEffectId());
        PerfStepMonitorAddParamHelperKt.LIZIZ(path, (ShortVideoContext) aLambdaS0S0331200_16.l2);
        path.param("is_success", aLambdaS0S0331200_16.z5);
        path.param("is_gif", aLambdaS0S0331200_16.z3);
        path.param("use_cache", aLambdaS0S0331200_16.z4);
        path.param("show_image_origin", aLambdaS0S0331200_16.i6);
        path.param("click_record_time", C683960QlT.LIZIZ);
        Long panelInfoInvokeTime1 = ((PropInfoData) aLambdaS0S0331200_16.l1).getPanelInfoInvokeTime1();
        long jLongValue7 = -1;
        if (panelInfoInvokeTime1 != null) {
            jLongValue = panelInfoInvokeTime1.longValue();
        } else {
            jLongValue = -1;
        }
        path.param("start_fetch_panel_info_time", jLongValue);
        Long receivePanelInfoTime3 = ((PropInfoData) aLambdaS0S0331200_16.l1).getReceivePanelInfoTime3();
        if (receivePanelInfoTime3 != null) {
            jLongValue2 = receivePanelInfoTime3.longValue();
        } else {
            jLongValue2 = -1;
        }
        path.param("finish_fetch_panel_info_time", jLongValue2);
        path.param("icon_bind_image_time", aLambdaS0S0331200_16.j7);
        path.param("icon_show_time", aLambdaS0S0331200_16.j8);
        Long panelInfoInvokeTime12 = ((PropInfoData) aLambdaS0S0331200_16.l1).getPanelInfoInvokeTime1();
        if (panelInfoInvokeTime12 != null) {
            jLongValue3 = panelInfoInvokeTime12.longValue();
        } else {
            jLongValue3 = -1;
        }
        path.param("panel_info_invoke_time1", jLongValue3);
        Long panelInfoInvokeTime = ((PropInfoData) aLambdaS0S0331200_16.l1).getPanelInfoInvokeTime();
        if (panelInfoInvokeTime != null) {
            jLongValue4 = panelInfoInvokeTime.longValue();
        } else {
            jLongValue4 = -1;
        }
        path.param("panel_info_invoke_time", jLongValue4);
        Long receivePanelInfoTime1 = ((PropInfoData) aLambdaS0S0331200_16.l1).getReceivePanelInfoTime1();
        if (receivePanelInfoTime1 != null) {
            jLongValue5 = receivePanelInfoTime1.longValue();
        } else {
            jLongValue5 = -1;
        }
        path.param("receive_panel_info_time1", jLongValue5);
        Long receivePanelInfoTime = ((PropInfoData) aLambdaS0S0331200_16.l1).getReceivePanelInfoTime();
        if (receivePanelInfoTime != null) {
            jLongValue6 = receivePanelInfoTime.longValue();
        } else {
            jLongValue6 = -1;
        }
        path.param("receive_panel_info_time", jLongValue6);
        Long setStickerTime = ((PropInfoData) aLambdaS0S0331200_16.l1).getSetStickerTime();
        if (setStickerTime != null) {
            jLongValue7 = setStickerTime.longValue();
        }
        path.param("set_sticker_duration", jLongValue7);
        path.step("icon_show", Long.valueOf(aLambdaS0S0331200_16.j8));
        path.pathEndWait("first_do_frame_end");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0331200_16(Effect effect, ShortVideoContext shortVideoContext, boolean z, boolean z2, boolean z3, int i, PropInfoData propInfoData, long j, long j2, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = effect;
        this.l2 = shortVideoContext;
        this.z5 = z;
        this.z3 = z2;
        this.z4 = z3;
        this.i6 = i;
        this.l1 = propInfoData;
        this.j7 = j;
        this.j8 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0331200_16(Effect effect, RecordStickerEntrancePresenter recordStickerEntrancePresenter, boolean z, boolean z2, boolean z3, int i, PropInfoData propInfoData, long j, long j2, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = effect;
        this.l2 = recordStickerEntrancePresenter;
        this.z5 = z;
        this.z3 = z2;
        this.z4 = z3;
        this.i6 = i;
        this.l1 = propInfoData;
        this.j7 = j;
        this.j8 = j2;
    }
}
