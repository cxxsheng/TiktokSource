package kotlin.jvm.internal;

import X.C05DQ;
import X.C1094360eTX;
import X.C1IB2;
import X.C20846616b7;
import X.C2397761Imx;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.order.PublishUtil;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.notes.presenter.MomentNotesReadPresenter;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceView;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceViewManager;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.Extra;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.effectmanager.common.exception.StatusCodeException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes38.dex */
public class ALambdaS93S1000000_42 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S1000000_42(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS93S1000000_42 aLambdaS93S1000000_42, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        TransmitHandler transmitHandler = PublishUtil.LIZ;
        PublishUtil.LJI(iIntValue, aLambdaS93S1000000_42.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS93S1000000_42 aLambdaS93S1000000_42, Object obj) {
        MomentNotesReadPresenter.LIZ = aLambdaS93S1000000_42.s0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS93S1000000_42 aLambdaS93S1000000_42, Object obj) {
        ImPlaneEntranceView v = (ImPlaneEntranceView) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        Set<ImPlaneEntranceView> set = ImPlaneEntranceViewManager.LIZ;
        ImPlaneEntranceViewManager.LJ(v, aLambdaS93S1000000_42.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS93S1000000_42 aLambdaS93S1000000_42, Object obj) {
        DuxPopupNotice it = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        Lazy<Map<String, String>> lazy = LinkSharePlatformAction.h;
        C1094360eTX.LIZIZ("close", aLambdaS93S1000000_42.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS93S1000000_42 aLambdaS93S1000000_42, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2397761Imx.LIZIZ.openShareBackFlowSettingDialog("share");
        Lazy<Map<String, String>> lazy = LinkSharePlatformAction.h;
        C1094360eTX.LIZIZ("click_privacy_settings", aLambdaS93S1000000_42.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS93S1000000_42 aLambdaS93S1000000_42, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(1, 15.0f);
        textView.setText(C1IB2.LIZJ);
        C05DQ.LIZ(textView, C1IB2.LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f062446), new ALambdaS93S1000000_42(aLambdaS93S1000000_42.s0, 6), null, 18);
        textView.setMaxLines(3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS93S1000000_42 aLambdaS93S1000000_42, Object obj) throws StatusCodeException {
        String logId;
        int type;
        C20846616b7 it = (C20846616b7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZJ() == 0) {
            StringBuilder sb = new StringBuilder();
            String str = "recommend";
            if (!Intrinsics.areEqual(aLambdaS93S1000000_42.s0, "recommend")) {
                str = "real time";
            }
            sb.append(str);
            sb.append(" anchor list: ");
            ArrayList arrayList = new ArrayList();
            List<AnchorPublishStruct> listLIZ = it.LIZ();
            if (listLIZ != null) {
                for (AnchorPublishStruct anchorPublishStruct : listLIZ) {
                    if (anchorPublishStruct != null) {
                        type = anchorPublishStruct.getType();
                    } else {
                        type = -1;
                    }
                    arrayList.add(Integer.valueOf(type));
                }
            }
            sb.append(arrayList);
            sb.append(", logId: ");
            Extra extraLIZIZ = it.LIZIZ();
            if (extraLIZIZ != null) {
                logId = extraLIZIZ.getLogId();
            } else {
                logId = null;
            }
            sb.append(logId);
            ALog.d("AnchorListManagerV1Impl", sb.toString());
            List<AnchorPublishStruct> listLIZ2 = it.LIZ();
            if (listLIZ2 == null) {
                listLIZ2 = CollectionsKt__CollectionsKt.emptyList();
            }
            return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filterNotNull(CollectionsKt___CollectionsKt.asSequence(listLIZ2)), AFLambdaS401S0000000_42.get$arr$(26)));
        }
        throw new StatusCodeException(it.LIZJ(), "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS93S1000000_42 aLambdaS93S1000000_42, Object obj) throws StatusCodeException {
        String logId;
        int type;
        C20846616b7 it = (C20846616b7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZJ() == 0) {
            StringBuilder sb = new StringBuilder();
            String str = "recommend";
            if (!Intrinsics.areEqual(aLambdaS93S1000000_42.s0, "recommend")) {
                str = "real time";
            }
            sb.append(str);
            sb.append(" anchor list: ");
            ArrayList arrayList = new ArrayList();
            List<AnchorPublishStruct> listLIZ = it.LIZ();
            if (listLIZ != null) {
                for (AnchorPublishStruct anchorPublishStruct : listLIZ) {
                    if (anchorPublishStruct != null) {
                        type = anchorPublishStruct.getType();
                    } else {
                        type = -1;
                    }
                    arrayList.add(Integer.valueOf(type));
                }
            }
            sb.append(arrayList);
            sb.append(", logId: ");
            Extra extraLIZIZ = it.LIZIZ();
            if (extraLIZIZ != null) {
                logId = extraLIZIZ.getLogId();
            } else {
                logId = null;
            }
            sb.append(logId);
            ALog.d("AnchorListManagerV2Impl", sb.toString());
            List<AnchorPublishStruct> listLIZ2 = it.LIZ();
            if (listLIZ2 == null) {
                listLIZ2 = CollectionsKt__CollectionsKt.emptyList();
            }
            return new Pair(SequencesKt___SequencesKt.toMutableList(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filterNotNull(CollectionsKt___CollectionsKt.asSequence(listLIZ2)), AFLambdaS401S0000000_42.get$arr$(27))), it.LIZLLL());
        }
        throw new StatusCodeException(it.LIZJ(), "");
    }
}
