package kotlin.jvm.internal;

import X.C0B0L;
import X.C0C4E;
import X.C0CBK;
import X.C0CF9;
import X.C0CKT;
import X.C12M5;
import X.C1621630sBy;
import X.C1762306oU;
import X.C2515909mk;
import X.C275840Akl;
import X.C277060Amj;
import X.C310650Bzo;
import X.C311320C2d;
import X.C312970C8m;
import X.C666540PyT;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.broadcast.audio.VoiceLiveThemeManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseFeedMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.floatwindow.applywindow.LinkmicApplyFloatWindowManager;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomGuestWidget;
import com.bytedance.android.live.multilink.impl.MultiLinkSeiIndicator;
import com.bytedance.android.livesdk.floatwindow.LiveFloatView;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.live.feedpersonalized.DrawRoomPersonalizedContext;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.slideuptip.LiveSlideUpTipsGuideStrategy;
import com.bytedance.android.livesdk.slideuptip.LiveSlideUpTipsGuideUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.feed.ILoadMore;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS111S0101000_6 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0101000_6(MultiLinkSeiIndicator multiLinkSeiIndicator, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = multiLinkSeiIndicator;
        this.i1 = i;
    }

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
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS111S0101000_6 aLambdaS111S0101000_6, Object obj) {
        return Boolean.valueOf(((List) obj).addAll(aLambdaS111S0101000_6.i1, (Collection) aLambdaS111S0101000_6.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS111S0101000_6 aLambdaS111S0101000_6, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("error_code", String.valueOf(aLambdaS111S0101000_6.i1));
        it.put("status", "2");
        it.put("duration", String.valueOf(System.currentTimeMillis() - ((C0B0L) aLambdaS111S0101000_6.l0).LJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS111S0101000_6 aLambdaS111S0101000_6, Object obj) {
        boolean z = C666540PyT.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Handler finish interval, value = ");
        sb.append(aLambdaS111S0101000_6.i1);
        C666540PyT.LIZ("AudioAnchorGuide", StringBuilderCache.release(sb), false);
        ((C0CBK) aLambdaS111S0101000_6.l0).c = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS111S0101000_6 aLambdaS111S0101000_6, Object obj) {
        Throwable th = (Throwable) obj;
        C0C4E c0c4eLIZ = ((VoiceLiveThemeManager) aLambdaS111S0101000_6.l0).LIZLLL.LIZ(aLambdaS111S0101000_6.i1);
        c0c4eLIZ.LIZ().setValue(c0c4eLIZ.LIZIZ().getValue());
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11b13d);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectTheme.failed ");
        sb.append(th);
        ALogger.e("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb));
        C0CF9.LIZIZ(th, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS111S0101000_6 aLambdaS111S0101000_6, Object obj) {
        C1762306oU c1762306oU;
        LiveFloatView floatView;
        Long l = (Long) obj;
        LiveFloatWindow liveFloatWindowLJI = ((LinkmicApplyFloatWindowManager) aLambdaS111S0101000_6.l0).LJI();
        View contentView = null;
        if (liveFloatWindowLJI != null && (floatView = liveFloatWindowLJI.getFloatView()) != null) {
            contentView = floatView.getContentView();
        }
        if ((contentView instanceof C1762306oU) && (c1762306oU = (C1762306oU) contentView) != null) {
            long j = aLambdaS111S0101000_6.i1;
            Intrinsics.checkNotNull(l);
            int iLongValue = (int) (j - l.longValue());
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119cb8);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            c1762306oU.LIZ(iLongValue, 12, strLJJIII);
        }
        if (((int) l.longValue()) == aLambdaS111S0101000_6.i1) {
            IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default((LinkmicApplyFloatWindowManager) aLambdaS111S0101000_6.l0, 0L, null, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS111S0101000_6 aLambdaS111S0101000_6, Object obj) {
        View contentView;
        LiveFloatView floatView;
        Long l = (Long) obj;
        LiveFloatWindow liveFloatWindowLJI = ((LinkmicApplyFloatWindowManager) aLambdaS111S0101000_6.l0).LJI();
        C1762306oU c1762306oU = null;
        if (liveFloatWindowLJI != null && (floatView = liveFloatWindowLJI.getFloatView()) != null) {
            contentView = floatView.getContentView();
        } else {
            contentView = null;
        }
        if (contentView instanceof C1762306oU) {
            c1762306oU = (C1762306oU) contentView;
        }
        if (c1762306oU != null) {
            long j = aLambdaS111S0101000_6.i1;
            Intrinsics.checkNotNull(l);
            int iLongValue = (int) (j - l.longValue());
            if (iLongValue == 3) {
                ViewGroup viewGroup = c1762306oU.h;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                ViewGroup viewGroup2 = c1762306oU.j;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
            }
            TextView textView = c1762306oU.k;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119b29, Integer.valueOf(iLongValue)));
            }
        }
        if (((int) l.longValue()) == aLambdaS111S0101000_6.i1) {
            ((LinkmicApplyFloatWindowManager) aLambdaS111S0101000_6.l0).LJFF(true);
            ((LinkmicApplyFloatWindowManager) aLambdaS111S0101000_6.l0).c = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS111S0101000_6 aLambdaS111S0101000_6, Object obj) {
        C1762306oU c1762306oU;
        LiveFloatView floatView;
        Long l = (Long) obj;
        LiveFloatWindow liveFloatWindowLJI = ((LinkmicApplyFloatWindowManager) aLambdaS111S0101000_6.l0).LJI();
        View contentView = null;
        if (liveFloatWindowLJI != null && (floatView = liveFloatWindowLJI.getFloatView()) != null) {
            contentView = floatView.getContentView();
        }
        if ((contentView instanceof C1762306oU) && (c1762306oU = (C1762306oU) contentView) != null) {
            long j = aLambdaS111S0101000_6.i1;
            Intrinsics.checkNotNull(l);
            int iLongValue = (int) (j - l.longValue());
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119cb7);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            c1762306oU.LIZ(iLongValue, 15, strLJJIII);
        }
        if (((int) l.longValue()) == aLambdaS111S0101000_6.i1) {
            IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default((LinkmicApplyFloatWindowManager) aLambdaS111S0101000_6.l0, 0L, null, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS111S0101000_6 aLambdaS111S0101000_6, Object obj) {
        ALogger.w("ttlive_link_video", " auto timer apply set show_mode to audio");
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null) {
            c311320C2dLIZ.ll1(VideoShowMode.AUDIO);
        }
        ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS111S0101000_6.l0).apply(new C312970C8m(0, 0, aLambdaS111S0101000_6.i1, 16, null, false, null, "video_auto_link_mic", 0, 0, 0, false, false, 0, null, null, 2, 130931));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS111S0101000_6 aLambdaS111S0101000_6, Object obj) throws JSONException {
        MultiLinkSeiIndicator multiLinkSeiIndicator = (MultiLinkSeiIndicator) aLambdaS111S0101000_6.l0;
        int i = aLambdaS111S0101000_6.i1;
        multiLinkSeiIndicator.getClass();
        HashMap map = new HashMap();
        HashMap<String, String> mapLIZ = multiLinkSeiIndicator.LIZ();
        if (mapLIZ != null) {
            map.putAll(mapLIZ);
        }
        map.put("current_mode", String.valueOf(i));
        MiddlewareLiveLogger.inst().sendLog("livesdk_multi_link_sei_time_out", map, IRoom.class);
        if (multiLinkSeiIndicator.LIZ.LIZ()) {
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            C0CKT.LJIJJ(LinkMonitorData.MultiLinkSeiTimeOut, jSONObject, 0, null, true, 12);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS111S0101000_6 aLambdaS111S0101000_6, Object obj) {
        int size;
        C275840Akl c275840Akl;
        NextLiveData nextLiveData;
        Pair pair = (Pair) obj;
        ((DrawRoomListProvider) aLambdaS111S0101000_6.l0).LJJJJL().LJIJJLI(BaseFeedMonitor.RequestType.SERVICE_REQUEST_TYPE_LOADMORE);
        if (pair == null) {
            DrawRoomListProvider drawRoomListProvider = (DrawRoomListProvider) aLambdaS111S0101000_6.l0;
            ILoadMore.ILoadMoreCallback iLoadMoreCallback = drawRoomListProvider.v1;
            if (iLoadMoreCallback != null) {
                iLoadMoreCallback.LIZ(0, drawRoomListProvider.LJJJI(drawRoomListProvider.r), false);
            }
            ((DrawRoomListProvider) aLambdaS111S0101000_6.l0).C = false;
        } else {
            ((DrawRoomListProvider) aLambdaS111S0101000_6.l0).LJJLIIJ((FeedExtra) pair.second);
            Object obj2 = pair.first;
            if (obj2 != null && !((List) obj2).isEmpty()) {
                DrawRoomListProvider drawRoomListProvider2 = (DrawRoomListProvider) aLambdaS111S0101000_6.l0;
                Object first = pair.first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                Object second = pair.second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                DrawRoomListProvider.LJJLIIIJJIZ(drawRoomListProvider2, (List) first, (FeedExtra) second, true, 0, false, false, 56);
                ((DrawRoomListProvider) aLambdaS111S0101000_6.l0).LJJI();
                DrawRoomListProvider drawRoomListProvider3 = (DrawRoomListProvider) aLambdaS111S0101000_6.l0;
                C275840Akl c275840Akl2 = drawRoomListProvider3.d;
                if (c275840Akl2 != null && c275840Akl2.o && (nextLiveData = c275840Akl2.c) != null) {
                    nextLiveData.setValue(new C277060Amj(drawRoomListProvider3.i, aLambdaS111S0101000_6.i1, false));
                }
                DrawRoomListProvider drawRoomListProvider4 = (DrawRoomListProvider) aLambdaS111S0101000_6.l0;
                drawRoomListProvider4.C = false;
                drawRoomListProvider4.I++;
                DrawRoomPersonalizedContext drawRoomPersonalizedContext = drawRoomListProvider4.P;
                if (drawRoomPersonalizedContext != null) {
                    drawRoomPersonalizedContext.LJ++;
                }
            }
            DrawRoomListProvider drawRoomListProvider5 = (DrawRoomListProvider) aLambdaS111S0101000_6.l0;
            FeedExtra feedExtra = drawRoomListProvider5.r;
            if (feedExtra != null && !feedExtra.hasMore && (c275840Akl = drawRoomListProvider5.d) != null && c275840Akl.o) {
                if (feedExtra != null) {
                    feedExtra.hasMore = true;
                }
                if (c275840Akl != null) {
                    c275840Akl.o = false;
                }
            }
            ILoadMore.ILoadMoreCallback iLoadMoreCallback2 = drawRoomListProvider5.v1;
            if (iLoadMoreCallback2 != null) {
                List list = (List) pair.first;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                DrawRoomListProvider drawRoomListProvider6 = (DrawRoomListProvider) aLambdaS111S0101000_6.l0;
                iLoadMoreCallback2.LIZ(size, drawRoomListProvider6.LJJJI(drawRoomListProvider6.r), false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS111S0101000_6 aLambdaS111S0101000_6, Object obj) {
        C2515909mk c2515909mk;
        long j;
        C12M5 c12m5 = (C12M5) obj;
        int i = aLambdaS111S0101000_6.i1;
        LiveSlideUpTipsGuideStrategy liveSlideUpTipsGuideStrategy = (LiveSlideUpTipsGuideStrategy) aLambdaS111S0101000_6.l0;
        if (i == liveSlideUpTipsGuideStrategy.LJIIJ) {
            String strRelease = null;
            if (c12m5 != null) {
                c2515909mk = (C2515909mk) c12m5.LIZJ;
            } else {
                c2515909mk = null;
            }
            liveSlideUpTipsGuideStrategy.LJIILJJIL = c2515909mk;
            if (liveSlideUpTipsGuideStrategy.LJFF()) {
                final LiveSlideUpTipsGuideStrategy liveSlideUpTipsGuideStrategy2 = (LiveSlideUpTipsGuideStrategy) aLambdaS111S0101000_6.l0;
                liveSlideUpTipsGuideStrategy2.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(liveSlideUpTipsGuideStrategy2.LIZIZ);
                sb.append('_');
                sb.append(liveSlideUpTipsGuideStrategy2.LIZJ);
                final String strRelease2 = StringBuilderCache.release(sb);
                if (LiveSlideUpTipsGuideUtil.LIZ(strRelease2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("postDelayAction, ");
                    sb2.append(liveSlideUpTipsGuideStrategy2.LIZIZ);
                    sb2.append(", ");
                    sb2.append(liveSlideUpTipsGuideStrategy2.LIZJ);
                    LiveSlideUpTipsGuideStrategy.LIZJ(StringBuilderCache.release(sb2));
                    TransmitHandler transmitHandler = liveSlideUpTipsGuideStrategy2.LJFF;
                    Runnable runnable = new Runnable() { // from class: X.0AjR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Function0<Unit> function0;
                            if (liveSlideUpTipsGuideStrategy2.LJFF() && C274600Ail.LIZ(strRelease2)) {
                                LiveSlideUpTipsGuideStrategy liveSlideUpTipsGuideStrategy3 = liveSlideUpTipsGuideStrategy2;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("isCanShow: ");
                                sb3.append(liveSlideUpTipsGuideStrategy2.LJIILL);
                                sb3.append(", hasEnter: ");
                                sb3.append(liveSlideUpTipsGuideStrategy2.LJIIIIZZ);
                                sb3.append(", hasValidLoad: ");
                                sb3.append(liveSlideUpTipsGuideStrategy2.LJ);
                                sb3.append(", isNotChanged:");
                                sb3.append(liveSlideUpTipsGuideStrategy2.LJIIIZ);
                                sb3.append(", isLiveGuideWidgetShown:");
                                sb3.append(liveSlideUpTipsGuideStrategy2.LJIILIIL);
                                String strRelease3 = StringBuilderCache.release(sb3);
                                liveSlideUpTipsGuideStrategy3.getClass();
                                LiveSlideUpTipsGuideStrategy.LIZJ(strRelease3);
                                LiveSlideUpTipsGuideStrategy liveSlideUpTipsGuideStrategy4 = liveSlideUpTipsGuideStrategy2;
                                if (liveSlideUpTipsGuideStrategy4.LJIIIZ && liveSlideUpTipsGuideStrategy4.LJIILL && liveSlideUpTipsGuideStrategy4.LJIIIIZZ && liveSlideUpTipsGuideStrategy4.LJ && !liveSlideUpTipsGuideStrategy4.LJIILIIL && (function0 = liveSlideUpTipsGuideStrategy4.LIZ) != null) {
                                    function0.invoke();
                                    return;
                                }
                                return;
                            }
                            LiveSlideUpTipsGuideStrategy liveSlideUpTipsGuideStrategy5 = liveSlideUpTipsGuideStrategy2;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("delay action not support, ");
                            sb4.append(liveSlideUpTipsGuideStrategy2.LIZIZ);
                            sb4.append(", ");
                            sb4.append(liveSlideUpTipsGuideStrategy2.LIZJ);
                            String strRelease4 = StringBuilderCache.release(sb4);
                            liveSlideUpTipsGuideStrategy5.getClass();
                            LiveSlideUpTipsGuideStrategy.LIZJ(strRelease4);
                        }
                    };
                    C2515909mk c2515909mk2 = liveSlideUpTipsGuideStrategy2.LJIILJJIL;
                    long j2 = 0;
                    if (c2515909mk2 != null) {
                        j = c2515909mk2.c;
                        if (j >= 0) {
                        }
                        transmitHandler.postDelayed(runnable, j2 * 1000);
                    } else {
                        j = 0;
                    }
                    j2 = j;
                    transmitHandler.postDelayed(runnable, j2 * 1000);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("postDelayAction source not support, ");
                    sb3.append(liveSlideUpTipsGuideStrategy2.LIZIZ);
                    sb3.append(", ");
                    sb3.append(liveSlideUpTipsGuideStrategy2.LIZJ);
                    LiveSlideUpTipsGuideStrategy.LIZJ(StringBuilderCache.release(sb3));
                }
            }
            LiveSlideUpTipsGuideStrategy liveSlideUpTipsGuideStrategy3 = (LiveSlideUpTipsGuideStrategy) aLambdaS111S0101000_6.l0;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("getSlideUpTips success ");
            C2515909mk c2515909mk3 = ((LiveSlideUpTipsGuideStrategy) aLambdaS111S0101000_6.l0).LJIILJJIL;
            if (c2515909mk3 != null) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(c2515909mk3.b);
                sb5.append(", ");
                sb5.append(c2515909mk3.c);
                sb5.append(", ");
                sb5.append(c2515909mk3.d);
                strRelease = StringBuilderCache.release(sb5);
            }
            sb4.append(strRelease);
            String strRelease3 = StringBuilderCache.release(sb4);
            liveSlideUpTipsGuideStrategy3.getClass();
            LiveSlideUpTipsGuideStrategy.LIZJ(strRelease3);
        } else {
            LiveSlideUpTipsGuideStrategy.LIZJ("getSlideUpTips success but page changed, so ignore");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS111S0101000_6(int i, int i2, Collection<? extends T> collection) {
        super(1);
        this.$t = collection;
        this.i1 = i;
        this.l0 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0101000_6(int i, C0CBK c0cbk, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c0cbk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0101000_6(int i, C0B0L c0b0l, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c0b0l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0101000_6(int i, LiveSlideUpTipsGuideStrategy liveSlideUpTipsGuideStrategy, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = liveSlideUpTipsGuideStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0101000_6(DrawRoomListProvider drawRoomListProvider, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = drawRoomListProvider;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0101000_6(LinkmicApplyFloatWindowManager linkmicApplyFloatWindowManager, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = linkmicApplyFloatWindowManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0101000_6(VoiceLiveThemeManager voiceLiveThemeManager, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = voiceLiveThemeManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0101000_6(MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = multiLinkVideoTalkRoomGuestWidget;
        this.i1 = i;
    }
}
