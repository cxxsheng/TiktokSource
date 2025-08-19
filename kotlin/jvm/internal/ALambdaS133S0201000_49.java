package kotlin.jvm.internal;

import X.AbstractC2285991ETa;
import X.C0Z4P;
import X.C1ETI;
import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.view.Surface;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.chatroom.record.LiveRecordPreviewDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.llm.assist.RAChatRecyclerAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.abtest.experiment.AsyncFixAB;
import com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager;
import com.ss.ugc.android.editor.track.maintrack.TrimTrackScrollerHelper;
import com.tt.miniapp.card.MiniAppCardClient;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class ALambdaS133S0201000_49 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS133S0201000_49 aLambdaS133S0201000_49) {
        ((LiveRecordPreviewDialog) aLambdaS133S0201000_49.l1).doSaveVideo(aLambdaS133S0201000_49.i2, (Function0) aLambdaS133S0201000_49.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS133S0201000_49 aLambdaS133S0201000_49) {
        ((Fragment) aLambdaS133S0201000_49.l1).startActivityForResult((Intent) aLambdaS133S0201000_49.l0, aLambdaS133S0201000_49.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS133S0201000_49 aLambdaS133S0201000_49) {
        ((androidx.fragment.app.Fragment) aLambdaS133S0201000_49.l1).startActivityForResult((Intent) aLambdaS133S0201000_49.l0, aLambdaS133S0201000_49.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS133S0201000_49 aLambdaS133S0201000_49) {
        return Boolean.valueOf(((Activity) aLambdaS133S0201000_49.l1).startActivityIfNeeded((Intent) aLambdaS133S0201000_49.l0, aLambdaS133S0201000_49.i2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS133S0201000_49 aLambdaS133S0201000_49) {
        ((TrimTrackScrollerHelper) aLambdaS133S0201000_49.l1).LIZ((RecyclerView) aLambdaS133S0201000_49.l0, aLambdaS133S0201000_49.i2, Integer.MIN_VALUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS133S0201000_49 aLambdaS133S0201000_49) {
        ((TrimTrackScrollerHelper) aLambdaS133S0201000_49.l1).LIZ((RecyclerView) aLambdaS133S0201000_49.l0, aLambdaS133S0201000_49.i2, Integer.MIN_VALUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS133S0201000_49 aLambdaS133S0201000_49) {
        RAChatRecyclerAdapter rAChatRecyclerAdapter = (RAChatRecyclerAdapter) aLambdaS133S0201000_49.l1;
        AbstractC2285991ETa abstractC2285991ETa = (AbstractC2285991ETa) ((ArrayList) rAChatRecyclerAdapter.b).get(aLambdaS133S0201000_49.i2);
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) aLambdaS133S0201000_49.l0;
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.llm.assist.RAChatRecyclerAdapter.MsgViewHolder<com.ss.android.ugc.aweme.feed.llm.assist.msg.RAMsgType>");
        ((C1ETI) viewHolder).i2(aLambdaS133S0201000_49.i2, abstractC2285991ETa);
        ((C1ETI) ((RecyclerView.ViewHolder) aLambdaS133S0201000_49.l0)).h2(abstractC2285991ETa);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS133S0201000_49 aLambdaS133S0201000_49) {
        RecyclerView.Adapter adapter;
        final RecyclerView.ViewHolder viewHolderCreateViewHolder;
        try {
            if (((AsyncBindManager) aLambdaS133S0201000_49.l1).LJFF.LJJIJLIJ(aLambdaS133S0201000_49.i2) && (adapter = ((AsyncBindManager) aLambdaS133S0201000_49.l1).LIZJ.getAdapter()) != null && (viewHolderCreateViewHolder = adapter.createViewHolder(((AsyncBindManager) aLambdaS133S0201000_49.l1).LIZJ, ((RecyclerView.ViewHolder) aLambdaS133S0201000_49.l0).getItemViewType())) != null) {
                ((AsyncBindManager) aLambdaS133S0201000_49.l1).LJ.invoke(viewHolderCreateViewHolder, Integer.valueOf(aLambdaS133S0201000_49.i2), null, Boolean.TRUE);
                if (AsyncFixAB.LIZIZ) {
                    final AsyncBindManager asyncBindManager = (AsyncBindManager) aLambdaS133S0201000_49.l1;
                    TimonTransmit.android_view_View_post(asyncBindManager.LIZJ, new Runnable() { // from class: X.1EmQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AsyncBindManager<Object> asyncBindManager2 = asyncBindManager;
                            if (asyncBindManager2.LJIIJJI) {
                                try {
                                    RecyclerView.Adapter adapter2 = asyncBindManager2.LIZJ.getAdapter();
                                    if (adapter2 != null) {
                                        adapter2.onViewRecycled(viewHolderCreateViewHolder);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.asy.pip1.AsyncBindManager$runAsyncParallel$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    C0Z4P.LJ(e);
                                }
                            }
                        }
                    });
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.asy.pip1.AsyncBindManager$runAsyncParallel$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C0Z4P.LJ(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS133S0201000_49 aLambdaS133S0201000_49) {
        View view = ((MiniAppCardClient) aLambdaS133S0201000_49.l1).mockView;
        if (view != null) {
            MiniAppCardClient miniAppCardClient = (MiniAppCardClient) aLambdaS133S0201000_49.l1;
            Surface surface = (Surface) aLambdaS133S0201000_49.l0;
            int i = aLambdaS133S0201000_49.i2;
            if (!miniAppCardClient.getCanvasRenderer().isEngineReady()) {
                miniAppCardClient.needResumeCast = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startCast needResumeCast=");
            sb.append(miniAppCardClient.needResumeCast);
            miniAppCardClient.logInfo(StringBuilderCache.release(sb));
            miniAppCardClient.getCanvasRenderer().addExtraSurfaceToBlit(view, surface, miniAppCardClient.mWidth, miniAppCardClient.mHeight, i);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0201000_49(Fragment fragment, Intent intent, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = fragment;
        this.l0 = intent;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0201000_49(Activity activity, Intent intent, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = activity;
        this.l0 = intent;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS133S0201000_49(LiveRecordPreviewDialog liveRecordPreviewDialog, LiveRecordPreviewDialog liveRecordPreviewDialog2, int i, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = liveRecordPreviewDialog;
        this.i2 = liveRecordPreviewDialog2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0201000_49(MiniAppCardClient miniAppCardClient, Surface surface, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = miniAppCardClient;
        this.l0 = surface;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0201000_49(TrimTrackScrollerHelper trimTrackScrollerHelper, int i, RecyclerView recyclerView, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = trimTrackScrollerHelper;
        this.i2 = i;
        this.l0 = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS133S0201000_49(AsyncBindManager asyncBindManager, AsyncBindManager<Object> asyncBindManager2, int i, RecyclerView.ViewHolder viewHolder) {
        super(0);
        this.$t = viewHolder;
        this.l1 = asyncBindManager;
        this.i2 = asyncBindManager2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0201000_49(androidx.fragment.app.Fragment fragment, Intent intent, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = fragment;
        this.l0 = intent;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0201000_49(RAChatRecyclerAdapter rAChatRecyclerAdapter, int i, RecyclerView.ViewHolder viewHolder, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = rAChatRecyclerAdapter;
        this.i2 = i;
        this.l0 = viewHolder;
    }
}
