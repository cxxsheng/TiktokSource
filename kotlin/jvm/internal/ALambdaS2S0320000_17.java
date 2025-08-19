package kotlin.jvm.internal;

import X.C0SNG;
import X.C0SSA;
import X.C0SST;
import X.C0SSX;
import X.C1AOH;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C501510Jes;
import X.C721270SAw;
import X.C722500SFp;
import X.C722540SFt;
import X.C724450SNc;
import android.app.Activity;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.android.editor.track.frame.RefreshFrom;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.holder.VideoTrackHolder;
import com.ss.ugc.android.editor.track.widget.TrackFlexibleRuler;
import java.util.HashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public class ALambdaS2S0320000_17 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0320000_17 aLambdaS2S0320000_17) {
        String str;
        boolean z = aLambdaS2S0320000_17.z3;
        Object obj = "";
        int i = R.string.__res_0x7f11218c;
        if (z && aLambdaS2S0320000_17.z4) {
            Activity activityLJ = C2274291DtI.LJ((InfiniMusicPreloadComponent) aLambdaS2S0320000_17.l2);
            if (((List) aLambdaS2S0320000_17.l1).size() > 1) {
                i = R.string.__res_0x7f11218d;
            }
            Object[] objArr = new Object[1];
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) aLambdaS2S0320000_17.l1);
            if (objFirstOrNull != null) {
                obj = objFirstOrNull;
            }
            objArr[0] = obj;
            String string = activityLJ.getString(i, objArr);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
            Activity activityLJ2 = C2274291DtI.LJ((InfiniMusicPreloadComponent) aLambdaS2S0320000_17.l2);
            String string2 = C2274291DtI.LJ((InfiniMusicPreloadComponent) aLambdaS2S0320000_17.l2).getString(R.string.__res_0x7f11218e);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c1aohLJLJLLL.LJJJLZIJ(activityLJ2, string, string2, new ALambdaS848S0100000_17((InfiniMusicPreloadComponent) aLambdaS2S0320000_17.l2, 612));
        } else if (((List) aLambdaS2S0320000_17.l1).size() == 1) {
            Object objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) aLambdaS2S0320000_17.l1);
            AVMusic aVMusic = (AVMusic) aLambdaS2S0320000_17.l0;
            if (aVMusic != null) {
                str = aVMusic.musicName;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(objFirstOrNull2, str)) {
                C1AOH c1aohLJLJLLL2 = C2268221DjV.LIZ().LJLJLLL();
                Activity activityLJ3 = C2274291DtI.LJ((InfiniMusicPreloadComponent) aLambdaS2S0320000_17.l2);
                Activity activityLJ4 = C2274291DtI.LJ((InfiniMusicPreloadComponent) aLambdaS2S0320000_17.l2);
                Object[] objArr2 = new Object[1];
                Object objFirstOrNull3 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) aLambdaS2S0320000_17.l1);
                if (objFirstOrNull3 != null) {
                    obj = objFirstOrNull3;
                }
                objArr2[0] = obj;
                String string3 = activityLJ4.getString(R.string.__res_0x7f11218c, objArr2);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = C2274291DtI.LJ((InfiniMusicPreloadComponent) aLambdaS2S0320000_17.l2).getString(R.string.__res_0x7f11218e);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                c1aohLJLJLLL2.LJJJLZIJ(activityLJ3, string3, string4, new ALambdaS848S0100000_17((InfiniMusicPreloadComponent) aLambdaS2S0320000_17.l2, 613));
            }
        }
        C722540SFt value = ((InfiniMusicPreloadComponent) aLambdaS2S0320000_17.l2).A.getValue();
        if (value != null && value.LIZ == InfiniMusicPreloadApi.LoadState.LOADING) {
            ((InfiniMusicPreloadComponent) aLambdaS2S0320000_17.l2).A.setValue(C722500SFp.LIZJ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0320000_17 aLambdaS2S0320000_17) {
        C0SST c0sst;
        RefreshFrom refreshFrom;
        try {
            VideoTrackHolder videoTrackHolder = ((TrackPanel) aLambdaS2S0320000_17.l2).getVideoTrackHolder();
            if (videoTrackHolder != null) {
                NLETrack nLETrack = (NLETrack) aLambdaS2S0320000_17.l0;
                boolean z = aLambdaS2S0320000_17.z3;
                if (aLambdaS2S0320000_17.z4) {
                    refreshFrom = RefreshFrom.INIT;
                } else {
                    refreshFrom = RefreshFrom.UNKNOWN;
                }
                videoTrackHolder.LIZIZ(nLETrack, z, refreshFrom);
            }
            long j = 1000;
            ((TrackFlexibleRuler) ((TrackPanel) aLambdaS2S0320000_17.l2).LJI(R.id._0iu_res_0x7f0aacca)).setDurationTime(((NLEModel) aLambdaS2S0320000_17.l1).LJJJLZIJ() / j);
            ((TrackPanel) aLambdaS2S0320000_17.l2).getClass();
            ((C0SSA) ((TrackPanel) aLambdaS2S0320000_17.l2).LJI(R.id.wyt)).LJJJLIIL(((NLEModel) aLambdaS2S0320000_17.l1).LJJJLZIJ() / j);
            ((TrackGroup) ((TrackPanel) aLambdaS2S0320000_17.l2).LJI(R.id.zb__res_0x7f0aa571)).setMainVideoDuration(((NLETrack) aLambdaS2S0320000_17.l0).LJJLIIIJILLIZJL() / j);
            switch (C0SNG.LIZ[((TrackPanel) aLambdaS2S0320000_17.l2).j.ordinal()]) {
                case 1:
                    ((TrackPanel) aLambdaS2S0320000_17.l2).getClass();
                    ((TrackPanel) aLambdaS2S0320000_17.l2).LJIIIIZZ();
                    TrackPanel trackPanel = (TrackPanel) aLambdaS2S0320000_17.l2;
                    trackPanel.u.addAll(trackPanel.n);
                    TrackPanel trackPanel2 = (TrackPanel) aLambdaS2S0320000_17.l2;
                    trackPanel2.u.addAll(trackPanel2.f14146t);
                    TrackPanel trackPanel3 = (TrackPanel) aLambdaS2S0320000_17.l2;
                    trackPanel3.LJIIIZ(trackPanel3.u);
                    if (((TrackPanel) aLambdaS2S0320000_17.l2).u.isEmpty()) {
                        ((TrackPanel) aLambdaS2S0320000_17.l2).LJIIJ(17.0f);
                        TrackPanel.LJIIJJI(12.0f, ((TrackPanel) aLambdaS2S0320000_17.l2).LJI(R.id.npr));
                        break;
                    } else {
                        ((TrackPanel) aLambdaS2S0320000_17.l2).LJIIJ(7.0f);
                        TrackPanel.LJIIJJI(2.0f, ((TrackPanel) aLambdaS2S0320000_17.l2).LJI(R.id.npr));
                        break;
                    }
                case 2:
                    TrackPanel trackPanel4 = (TrackPanel) aLambdaS2S0320000_17.l2;
                    trackPanel4.u.addAll(trackPanel4.n);
                    break;
                case 3:
                    TrackPanel trackPanel5 = (TrackPanel) aLambdaS2S0320000_17.l2;
                    trackPanel5.u.addAll(trackPanel5.f14146t);
                    break;
                case 4:
                    TrackPanel trackPanel6 = (TrackPanel) aLambdaS2S0320000_17.l2;
                    trackPanel6.u.addAll(trackPanel6.f14146t);
                    break;
                case 5:
                case 6:
                    TrackPanel trackPanel7 = (TrackPanel) aLambdaS2S0320000_17.l2;
                    trackPanel7.u.addAll(trackPanel7.o);
                    TrackPanel trackPanel8 = (TrackPanel) aLambdaS2S0320000_17.l2;
                    trackPanel8.u.addAll(trackPanel8.r);
                    break;
                case 7:
                    TrackPanel trackPanel9 = (TrackPanel) aLambdaS2S0320000_17.l2;
                    trackPanel9.u.addAll(trackPanel9.s);
                    break;
                case 8:
                    TrackPanel trackPanel10 = (TrackPanel) aLambdaS2S0320000_17.l2;
                    trackPanel10.u.addAll(trackPanel10.q);
                    break;
                case 9:
                    TrackPanel trackPanel11 = (TrackPanel) aLambdaS2S0320000_17.l2;
                    trackPanel11.u.addAll(trackPanel11.p);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            C0SSX subTrackAdapter = ((TrackPanel) aLambdaS2S0320000_17.l2).getSubTrackAdapter();
            if ((subTrackAdapter instanceof C0SST) && (c0sst = (C0SST) subTrackAdapter) != null) {
                c0sst.LJIJ(((TrackPanel) aLambdaS2S0320000_17.l2).u);
            }
            if (((TrackPanel) aLambdaS2S0320000_17.l2).getTimestamp() > ((NLEModel) aLambdaS2S0320000_17.l1).LJJJLZIJ() / j) {
                ((TrackPanel) aLambdaS2S0320000_17.l2).LJJIIZI(new C724450SNc(((NLEModel) aLambdaS2S0320000_17.l1).LJJJLZIJ(), false, false));
            }
            if (((TrackPanel) aLambdaS2S0320000_17.l2).v) {
                if (!r1.u.isEmpty()) {
                    C501510Jes.LIZIZ(500L, new ALambdaS848S0100000_17((TrackPanel) aLambdaS2S0320000_17.l2, 1391));
                }
                final TrackPanel trackPanel12 = (TrackPanel) aLambdaS2S0320000_17.l2;
                TimonTransmit.android_view_View_post(trackPanel12, new Runnable() { // from class: X.0SSC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        VideoTrackHolder videoTrackHolder2;
                        HashMap<String, Object> map = C0SO6.LIZ;
                        if (((Boolean) C0SO6.LIZ(SettingsKey.DOUYIN_EDIT_MODE, Boolean.FALSE)).booleanValue() && (videoTrackHolder2 = trackPanel12.getVideoTrackHolder()) != null) {
                            videoTrackHolder2.b.F.LJIILLIIL(0, true);
                        }
                    }
                });
                ((TrackPanel) aLambdaS2S0320000_17.l2).setFirst(false);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.TrackPanel$updateNLEModel$2$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            String str = ((TrackPanel) aLambdaS2S0320000_17.l2).c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update model failed catch exception ");
            sb.append(e);
            C721270SAw.LIZLLL(str, StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0320000_17(boolean z, boolean z2, boolean z3, InfiniMusicPreloadComponent infiniMusicPreloadComponent, List<String> list, AVMusic aVMusic) {
        super(0);
        this.$t = aVMusic;
        this.z3 = z;
        this.z4 = z2;
        this.l2 = z3;
        this.l1 = infiniMusicPreloadComponent;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0320000_17(TrackPanel trackPanel, NLETrack nLETrack, boolean z, boolean z2, NLEModel nLEModel, int i) {
        super(0);
        this.$t = i;
        this.l2 = trackPanel;
        this.l0 = nLETrack;
        this.z3 = z;
        this.z4 = z2;
        this.l1 = nLEModel;
    }
}
