package kotlin.jvm.internal;

import X.C1139680fed;
import X.C1695730u7U;
import X.C1785820wSn;
import X.C2310708uk;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Looper;
import android.util.LruCache;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.colouring.HorizontalVideoLocalColouring;
import com.ss.android.ugc.aweme.feed.ui.colouring.HorizontalVideoLocalColouring$fillColor$2$1;
import com.ss.android.ugc.aweme.feed.ui.colouring.HorizontalVideoLocalColouring$fillColor$3$1;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.android.ugc.aweme.ml.video.db.AlbumExtDao;
import com.ss.android.ugc.aweme.o.videocolouring.utils.DVideoColouring;
import com.ss.android.ugc.aweme.playlet.center.widget.PlayletPageAppWidgetGuideHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class ALambdaS86S1200000_4 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS86S1200000_4 aLambdaS86S1200000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            Function0 function0 = (Function0) aLambdaS86S1200000_4.l1;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            ((PlayletPageAppWidgetGuideHolder) aLambdaS86S1200000_4.l2).LJFF(aLambdaS86S1200000_4.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS86S1200000_4 aLambdaS86S1200000_4, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((HorizontalVideoLocalColouring) aLambdaS86S1200000_4.l2).LIZIZ()) {
            HorizontalVideoLocalColouring.g.put(aLambdaS86S1200000_4.s0, Integer.valueOf(ViewCompat.MEASURED_STATE_MASK));
        } else {
            HorizontalVideoLocalColouring horizontalVideoLocalColouring = (HorizontalVideoLocalColouring) aLambdaS86S1200000_4.l2;
            BuildersKt__Builders_commonKt.launch$default(horizontalVideoLocalColouring, null, null, new HorizontalVideoLocalColouring$fillColor$3$1(it, horizontalVideoLocalColouring, aLambdaS86S1200000_4.s0, (Aweme) aLambdaS86S1200000_4.l1, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS86S1200000_4 aLambdaS86S1200000_4, Object obj) {
        int iHashCode;
        final Bitmap bitmap = (Bitmap) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("内存地址：");
        if (bitmap != null) {
            iHashCode = bitmap.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        StringBuilderCache.release(sb);
        final Object obj2 = ((WeakReference) aLambdaS86S1200000_4.l2).get();
        if (obj2 != null) {
            View view = (View) obj2;
            Object tag = view.getTag(R.id.blm);
            if ((tag instanceof String) && tag != null && !(!Intrinsics.areEqual(tag, aLambdaS86S1200000_4.s0))) {
                final Resources resources = ((NodeHolder) aLambdaS86S1200000_4.l1).LJIIIZ.getResources();
                Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
                if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper), ThreadMethodProxy.currentThread())) {
                    view.setBackground(new BitmapDrawable(resources, bitmap));
                } else {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.08dn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((View) obj2).setBackground(new BitmapDrawable(resources, bitmap));
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS86S1200000_4 aLambdaS86S1200000_4, Object obj) {
        final Bitmap bitmap = (Bitmap) obj;
        final View view = (View) ((WeakReference) aLambdaS86S1200000_4.l2).get();
        if (view != null) {
            String str = aLambdaS86S1200000_4.s0;
            com.bytedance.locallife.tempo2.view.holder.NodeHolder nodeHolder = (com.bytedance.locallife.tempo2.view.holder.NodeHolder) aLambdaS86S1200000_4.l1;
            Object tag = view.getTag(R.id.blm);
            if ((tag instanceof String) && tag != null && Intrinsics.areEqual(tag, str)) {
                final Resources resources = nodeHolder.LIZ.getResources();
                if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                    view.setBackground(new BitmapDrawable(resources, bitmap));
                } else {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.08Z0
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            view.setBackground(new BitmapDrawable(resources, bitmap));
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS86S1200000_4 aLambdaS86S1200000_4, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((HorizontalVideoLocalColouring) aLambdaS86S1200000_4.l2).LIZIZ()) {
            HorizontalVideoLocalColouring.g.put(aLambdaS86S1200000_4.s0, Integer.valueOf(ViewCompat.MEASURED_STATE_MASK));
            LruCache<String, Integer> lruCache = DVideoColouring.LIZ;
            DVideoColouring.LIZ.put(aLambdaS86S1200000_4.s0, Integer.valueOf(ViewCompat.MEASURED_STATE_MASK));
        } else {
            HorizontalVideoLocalColouring horizontalVideoLocalColouring = (HorizontalVideoLocalColouring) aLambdaS86S1200000_4.l2;
            BuildersKt__Builders_commonKt.launch$default(horizontalVideoLocalColouring, null, null, new HorizontalVideoLocalColouring$fillColor$2$1(it, horizontalVideoLocalColouring, aLambdaS86S1200000_4.s0, (Aweme) aLambdaS86S1200000_4.l1, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS86S1200000_4 aLambdaS86S1200000_4, Object obj) {
        Throwable th = (Throwable) obj;
        String str = ((LottieFileManager) aLambdaS86S1200000_4.l2).LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadLottieInner failed: t=");
        sb.append(th);
        ALog.e(str, StringBuilderCache.release(sb));
        String str2 = aLambdaS86S1200000_4.s0;
        String str3 = C1139680fed.LJIILLIIL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("load fail: e=");
        sb2.append(th.getMessage());
        C1139680fed.LIZJ(str2, str3, StringBuilderCache.release(sb2));
        Function1 function1 = (Function1) aLambdaS86S1200000_4.l1;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS86S1200000_4 aLambdaS86S1200000_4, Object obj) {
        Integer numValueOf;
        C1785820wSn c1785820wSn;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = aLambdaS86S1200000_4.s0;
        if (str != null && str.length() != 0 && (c1785820wSn = AlbumExtDao.LIZ.get(AlbumExtDao.LIZJ(str))) != null) {
            c1785820wSn.LJ = 1;
            AlbumExtDao.LJ(c1785820wSn);
        }
        ((C2310708uk) aLambdaS86S1200000_4.l2).LLLIL();
        Aweme aweme = ((LandscapeFeedItem) aLambdaS86S1200000_4.l1).getAweme();
        String str2 = ((C2310708uk) aLambdaS86S1200000_4.l2).LLJZ().g1;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        String aid = null;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        if (aweme != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme));
        eventMapBuilderNewBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
        eventMapBuilderNewBuilder.appendParam("skip_status", "on");
        eventMapBuilderNewBuilder.appendParam("skip_set_source", "on_video_left");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_lv_skip", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logSkipAlbumSwitch", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS86S1200000_4(WeakReference weakReference, WeakReference<View> weakReference2, String str, com.bytedance.locallife.tempo2.view.holder.NodeHolder nodeHolder) {
        super(1);
        this.$t = nodeHolder;
        this.l2 = weakReference;
        this.s0 = weakReference2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S1200000_4(WeakReference weakReference, String str, NodeHolder nodeHolder, int i) {
        super(1);
        this.$t = i;
        this.l2 = weakReference;
        this.s0 = str;
        this.l1 = nodeHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S1200000_4(HorizontalVideoLocalColouring horizontalVideoLocalColouring, String str, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l2 = horizontalVideoLocalColouring;
        this.s0 = str;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS86S1200000_4(Function0 function0, Function0<Unit> function02, PlayletPageAppWidgetGuideHolder playletPageAppWidgetGuideHolder, String str) {
        super(1);
        this.$t = str;
        this.l1 = function0;
        this.l2 = function02;
        this.s0 = playletPageAppWidgetGuideHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS86S1200000_4(LottieFileManager lottieFileManager, LottieFileManager lottieFileManager2, String str, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = lottieFileManager;
        this.s0 = lottieFileManager2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S1200000_4(String str, C2310708uk c2310708uk, LandscapeFeedItem landscapeFeedItem, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = c2310708uk;
        this.l1 = landscapeFeedItem;
    }
}
