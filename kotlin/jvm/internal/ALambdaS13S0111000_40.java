package kotlin.jvm.internal;

import X.C144L;
import android.net.Uri;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.SimVideoBoxForLynx;
import com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.control.VideoControl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class ALambdaS13S0111000_40 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public boolean z1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S0111000_40 aLambdaS13S0111000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResult: position=");
        sb.append(aLambdaS13S0111000_40.i2);
        sb.append(", isCache=");
        sb.append(HangoutUtilsKt.LJFF((Aweme) aLambdaS13S0111000_40.l0));
        sb.append(", isSuccess=");
        sb.append(aLambdaS13S0111000_40.z1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S0111000_40 aLambdaS13S0111000_40) {
        int duration;
        Video video;
        ECVideoBoxForGiftList eCVideoBoxForGiftList = (ECVideoBoxForGiftList) aLambdaS13S0111000_40.l0;
        final VideoControl videoControl = eCVideoBoxForGiftList.z;
        if (videoControl != null) {
            int i = aLambdaS13S0111000_40.i2;
            boolean z = aLambdaS13S0111000_40.z1;
            float f = i;
            Aweme aweme = eCVideoBoxForGiftList.c;
            if (aweme != null && (video = aweme.getVideo()) != null) {
                duration = video.getDuration();
            } else {
                IPlayerManager iPlayerManager = videoControl.LIZIZ;
                if (iPlayerManager != null) {
                    duration = (int) iPlayerManager.getDuration();
                } else {
                    duration = 100;
                }
            }
            float f2 = (f / duration) * 100;
            if (f2 >= 100.0f) {
                if (eCVideoBoxForGiftList.r) {
                    eCVideoBoxForGiftList.onPlayCompleted(eCVideoBoxForGiftList.o);
                } else {
                    Uri uri = eCVideoBoxForGiftList.b;
                    String queryParameter = null;
                    if (uri != null && Boolean.valueOf(uri.isHierarchical()).booleanValue()) {
                        queryParameter = uri.getQueryParameter("play_url");
                    }
                    eCVideoBoxForGiftList.onPlayCompleted(queryParameter);
                }
            } else {
                IPlayerManager iPlayerManager2 = videoControl.LIZIZ;
                if (iPlayerManager2 != null) {
                    iPlayerManager2.seek(f2);
                }
            }
            if (!z) {
                TimonTransmit.android_view_View_postDelayed(eCVideoBoxForGiftList, new Runnable() { // from class: X.144B
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        videoControl.LJFF();
                    }
                }, 500L);
            }
        }
        ((ECVideoBoxForGiftList) aLambdaS13S0111000_40.l0).y = !aLambdaS13S0111000_40.z1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S0111000_40 aLambdaS13S0111000_40) {
        int duration;
        Video video;
        ECVideoBoxForLynx eCVideoBoxForLynx = (ECVideoBoxForLynx) aLambdaS13S0111000_40.l0;
        final VideoControl videoControl = eCVideoBoxForLynx.G;
        if (videoControl != null) {
            int i = aLambdaS13S0111000_40.i2;
            boolean z = aLambdaS13S0111000_40.z1;
            float f = i;
            Aweme aweme = eCVideoBoxForLynx.c;
            if (aweme != null && (video = aweme.getVideo()) != null) {
                duration = video.getDuration();
            } else {
                IPlayerManager iPlayerManager = videoControl.LIZIZ;
                if (iPlayerManager != null) {
                    duration = (int) iPlayerManager.getDuration();
                } else {
                    duration = 100;
                }
            }
            float f2 = (f / duration) * 100;
            eCVideoBoxForLynx.LJI("onSeeked", MapsKt__MapsKt.hashMapOf(TuplesKt.to("progress", Integer.valueOf(i))));
            if (f2 >= 100.0f) {
                if (eCVideoBoxForLynx.x) {
                    eCVideoBoxForLynx.onPlayCompleted(eCVideoBoxForLynx.u);
                } else {
                    Uri uri = eCVideoBoxForLynx.b;
                    String queryParameter = null;
                    if (uri != null && Boolean.valueOf(uri.isHierarchical()).booleanValue()) {
                        queryParameter = uri.getQueryParameter("play_url");
                    }
                    eCVideoBoxForLynx.onPlayCompleted(queryParameter);
                }
            } else {
                IPlayerManager iPlayerManager2 = videoControl.LIZIZ;
                if (iPlayerManager2 != null) {
                    iPlayerManager2.seek(f2);
                }
            }
            if (!z) {
                TimonTransmit.android_view_View_postDelayed(eCVideoBoxForLynx, new Runnable() { // from class: X.143q
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        videoControl.LJFF();
                    }
                }, 500L);
            }
        }
        ((ECVideoBoxForLynx) aLambdaS13S0111000_40.l0).F = !aLambdaS13S0111000_40.z1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS13S0111000_40 aLambdaS13S0111000_40) {
        int duration;
        Video video;
        SimVideoBoxForLynx simVideoBoxForLynx = (SimVideoBoxForLynx) aLambdaS13S0111000_40.l0;
        final C144L c144l = simVideoBoxForLynx.G;
        if (c144l != null) {
            int i = aLambdaS13S0111000_40.i2;
            boolean z = aLambdaS13S0111000_40.z1;
            float f = i;
            Aweme aweme = simVideoBoxForLynx.c;
            if (aweme != null && (video = aweme.getVideo()) != null) {
                duration = video.getDuration();
            } else {
                C144L c144l2 = simVideoBoxForLynx.G;
                if (c144l2 != null) {
                    duration = (int) c144l2.getDuration();
                } else {
                    duration = 100;
                }
            }
            float f2 = (f / duration) * 100;
            simVideoBoxForLynx.LJI("onSeeked", MapsKt__MapsKt.hashMapOf(TuplesKt.to("progress", Integer.valueOf(i))));
            if (f2 >= 100.0f) {
                if (simVideoBoxForLynx.q) {
                    simVideoBoxForLynx.onPlayCompleted(simVideoBoxForLynx.n);
                } else {
                    Uri uri = simVideoBoxForLynx.b;
                    String queryParameter = null;
                    if (uri != null && Boolean.valueOf(uri.isHierarchical()).booleanValue()) {
                        queryParameter = uri.getQueryParameter("play_url");
                    }
                    simVideoBoxForLynx.onPlayCompleted(queryParameter);
                }
            } else {
                c144l.seekTo(f2);
            }
            if (!z) {
                TimonTransmit.android_view_View_postDelayed(c144l, new Runnable() { // from class: X.144P
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c144l.pause();
                    }
                }, 500L);
            }
        }
        ((SimVideoBoxForLynx) aLambdaS13S0111000_40.l0).D = !aLambdaS13S0111000_40.z1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS13S0111000_40 aLambdaS13S0111000_40) {
        int duration;
        Video video;
        DeclarativeVideoPlayBox declarativeVideoPlayBox = (DeclarativeVideoPlayBox) aLambdaS13S0111000_40.l0;
        final VideoControl videoControl = declarativeVideoPlayBox.I;
        if (videoControl != null) {
            int i = aLambdaS13S0111000_40.i2;
            boolean z = aLambdaS13S0111000_40.z1;
            float f = i;
            Aweme aweme = declarativeVideoPlayBox.d;
            if (aweme != null && (video = aweme.getVideo()) != null) {
                duration = video.getDuration();
            } else {
                IPlayerManager iPlayerManager = videoControl.LIZIZ;
                if (iPlayerManager != null) {
                    duration = (int) iPlayerManager.getDuration();
                } else {
                    duration = 100;
                }
            }
            float f2 = (f / duration) * 100;
            declarativeVideoPlayBox.LJIIJJI("onSeeked", MapsKt__MapsKt.hashMapOf(TuplesKt.to("progress", Integer.valueOf(i))));
            if (f2 >= 100.0f) {
                if (declarativeVideoPlayBox.u) {
                    declarativeVideoPlayBox.onPlayCompleted(declarativeVideoPlayBox.s);
                } else {
                    Uri uri = declarativeVideoPlayBox.c;
                    String queryParameter = null;
                    if (uri != null && Boolean.valueOf(uri.isHierarchical()).booleanValue()) {
                        queryParameter = uri.getQueryParameter("play_url");
                    }
                    declarativeVideoPlayBox.onPlayCompleted(queryParameter);
                }
            } else {
                IPlayerManager iPlayerManager2 = videoControl.LIZIZ;
                if (iPlayerManager2 != null) {
                    iPlayerManager2.seek(f2);
                }
            }
            if (!z) {
                TimonTransmit.android_view_View_postDelayed(declarativeVideoPlayBox, new Runnable() { // from class: X.143v
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        videoControl.LJFF();
                    }
                }, 500L);
            }
        }
        ((DeclarativeVideoPlayBox) aLambdaS13S0111000_40.l0).H = !aLambdaS13S0111000_40.z1;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0111000_40(ECVideoBoxForLynx eCVideoBoxForLynx, boolean z, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = eCVideoBoxForLynx;
        this.z1 = z;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0111000_40(ECVideoBoxForGiftList eCVideoBoxForGiftList, boolean z, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = eCVideoBoxForGiftList;
        this.z1 = z;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0111000_40(DeclarativeVideoPlayBox declarativeVideoPlayBox, boolean z, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = declarativeVideoPlayBox;
        this.z1 = z;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0111000_40(SimVideoBoxForLynx simVideoBoxForLynx, boolean z, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = simVideoBoxForLynx;
        this.z1 = z;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0111000_40(int i, Aweme aweme, boolean z, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l0 = aweme;
        this.z1 = z;
    }
}
