package kotlin.jvm.internal;

import X.C1BQX;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteEditPageState;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.PlayerLayerVisibilityState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public class ALambdaS30S0010000_20 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0010000_20(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S0010000_20 aLambdaS30S0010000_20, Object obj) {
        NoteEditPageState setState = (NoteEditPageState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.videoTimestamp, setState.inputText, aLambdaS30S0010000_20.z0, setState.isSuccessCommit, setState.showingDialog, setState.isKeyBoardOpen);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S0010000_20 aLambdaS30S0010000_20, Object obj) {
        NoteEditPageState setState = (NoteEditPageState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.videoTimestamp, setState.inputText, setState.isPublic, setState.isSuccessCommit, setState.showingDialog, aLambdaS30S0010000_20.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS30S0010000_20 aLambdaS30S0010000_20, Object obj) {
        boolean zIsSpeedPanelShow;
        PlayerLayerVisibilityState setState = (PlayerLayerVisibilityState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (aLambdaS30S0010000_20.z0) {
            zIsSpeedPanelShow = false;
        } else {
            zIsSpeedPanelShow = setState.isSpeedPanelShow();
        }
        return setState.copy(zIsSpeedPanelShow, aLambdaS30S0010000_20.z0, setState.showCompleteLayer);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS30S0010000_20 aLambdaS30S0010000_20, Object obj) {
        boolean zIsResolutionPanelShow;
        PlayerLayerVisibilityState setState = (PlayerLayerVisibilityState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS30S0010000_20.z0;
        if (z) {
            zIsResolutionPanelShow = false;
        } else {
            zIsResolutionPanelShow = setState.isResolutionPanelShow();
        }
        return setState.copy(z, zIsResolutionPanelShow, setState.showCompleteLayer);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS30S0010000_20 aLambdaS30S0010000_20, Object obj) {
        String str;
        EventMapBuilder emitBlockingWordsEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(emitBlockingWordsEvent, "$this$emitBlockingWordsEvent");
        if (aLambdaS30S0010000_20.z0) {
            str = "on";
        } else {
            str = " off";
        }
        emitBlockingWordsEvent.appendParam("switch_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS30S0010000_20 aLambdaS30S0010000_20, Object obj) {
        String str;
        EventMapBuilder emitBlockingWordsEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(emitBlockingWordsEvent, "$this$emitBlockingWordsEvent");
        if (aLambdaS30S0010000_20.z0) {
            str = "on";
        } else {
            str = " off";
        }
        emitBlockingWordsEvent.appendParam("switch_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS30S0010000_20 aLambdaS30S0010000_20, Object obj) {
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update data failed.cache:");
        sb.append(aLambdaS30S0010000_20.z0);
        c1bqx.LIZIZ("RecentlyAppsComponent", StringBuilderCache.release(sb), (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS30S0010000_20 aLambdaS30S0010000_20, Object obj) {
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setWalletAssetInfoState:");
        sb.append(aLambdaS30S0010000_20.z0);
        sb.append(", response:");
        sb.append((BaseResponse) obj);
        c1bqx.LIZLLL("SideBarWalletViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS30S0010000_20 aLambdaS30S0010000_20, Object obj) {
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setWalletAssetInfoState:");
        sb.append(aLambdaS30S0010000_20.z0);
        sb.append(", error");
        c1bqx.LIZIZ("SideBarWalletViewModel", StringBuilderCache.release(sb), (Throwable) obj);
        return Unit.INSTANCE;
    }
}
