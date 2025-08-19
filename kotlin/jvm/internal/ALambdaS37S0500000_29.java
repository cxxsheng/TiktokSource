package kotlin.jvm.internal;

import X.C1357880lKZ;
import X.C1366190lXy;
import X.C1394690mHw;
import X.C1399080mP1;
import X.C1400110mQg;
import X.C1680090tiG;
import X.C2337208z1;
import X.C540660L2f;
import X.C635802Th;
import X.C701120RVj;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.TotalSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.uni.UniOSeekBar;
import com.ss.android.ugc.aweme.playlet.playfailed.SeriesRefreshVM;
import com.ss.android.ugc.aweme.shortvideo.payment.presenter.PreviewSeekBarPresenter;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditLogStickerDownloadObserver;
import com.ss.android.ugc.aweme.tools.infini.effect.mob.EditLogStickerDownloadObserver;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;
import org.json.JSONException;

/* loaded from: classes24.dex */
public class ALambdaS37S0500000_29 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S0500000_29 aLambdaS37S0500000_29, Object obj) {
        ((Map) aLambdaS37S0500000_29.l1).put("load_type", "series_aweme");
        Function1 function1 = (Function1) aLambdaS37S0500000_29.l3;
        SeriesRefreshVM seriesRefreshVM = (SeriesRefreshVM) aLambdaS37S0500000_29.l4;
        FeedParam feedParam = (FeedParam) aLambdaS37S0500000_29.l2;
        Map map = (Map) aLambdaS37S0500000_29.l1;
        seriesRefreshVM.getClass();
        function1.invoke(SeriesRefreshVM.Yk1((Aweme) obj, feedParam, map));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S0500000_29 aLambdaS37S0500000_29, Object obj) throws JSONException {
        boolean z;
        Integer num = (Integer) obj;
        TotalSeekbarConfig seekbarConfig = ((OSeekbarConfig) aLambdaS37S0500000_29.l0).getSeekbarConfig();
        if (num.intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        seekbarConfig.setEnable(z);
        long j = ((PreviewSeekBarPresenter) aLambdaS37S0500000_29.l4).LLJL().f3302t;
        NextLiveData<C1366190lXy> nextLiveData = ((C2337208z1) aLambdaS37S0500000_29.l3).d;
        C1366190lXy c1366190lXy = new C1366190lXy();
        c1366190lXy.LIZ = 0;
        C635802Th.LIZ(nextLiveData, c1366190lXy);
        if (j > 0) {
            ((PreviewSeekBarPresenter) aLambdaS37S0500000_29.l4).c.setPreviewEndTime((int) ((num.intValue() / j) * 100));
            ((OSeekbarConfig) aLambdaS37S0500000_29.l0).getSeekbarConfig().setEnableRange(new IntRange(0, ((PreviewSeekBarPresenter) aLambdaS37S0500000_29.l4).c.getPreviewEndTime()));
            UniOSeekBar uniOSeekBar = (UniOSeekBar) aLambdaS37S0500000_29.l1;
            ((C1400110mQg) aLambdaS37S0500000_29.l2).getClass();
            C1399080mP1 c1399080mP1 = new C1399080mP1();
            ((C1400110mQg) aLambdaS37S0500000_29.l2).getClass();
            uniOSeekBar.bind(c1399080mP1, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS37S0500000_29 aLambdaS37S0500000_29, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            C1394690mHw c1394690mHw = (C1394690mHw) aLambdaS37S0500000_29.l4;
            int height = ((Bitmap) aLambdaS37S0500000_29.l3).getHeight();
            if (!c1394690mHw.LIZLLL) {
                c1394690mHw.LIZIZ.setShader(new LinearGradient(0.0f, height - 300, 0.0f, height, 0, c1394690mHw.LIZJ, Shader.TileMode.CLAMP));
                c1394690mHw.LIZLLL = true;
            }
            ((Canvas) aLambdaS37S0500000_29.l1).drawRect(0.0f, ((Bitmap) aLambdaS37S0500000_29.l3).getHeight() - 300, ((Bitmap) aLambdaS37S0500000_29.l3).getWidth(), ((Bitmap) aLambdaS37S0500000_29.l3).getHeight(), ((C1394690mHw) aLambdaS37S0500000_29.l4).LIZIZ);
            Canvas canvas = (Canvas) aLambdaS37S0500000_29.l1;
            C1394690mHw c1394690mHw2 = (C1394690mHw) aLambdaS37S0500000_29.l4;
            Bitmap bitmap2 = (Bitmap) aLambdaS37S0500000_29.l3;
            canvas.drawBitmap(bitmap, (Rect) null, new Rect((int) ((bitmap2.getWidth() - (bitmap.getWidth() * (c1394690mHw2.LJ / bitmap.getHeight()))) - c1394690mHw2.LJFF), (bitmap2.getHeight() - c1394690mHw2.LJ) - c1394690mHw2.LJFF, bitmap2.getWidth() - c1394690mHw2.LJFF, bitmap2.getHeight() - c1394690mHw2.LJFF), (Paint) null);
            ((Canvas) aLambdaS37S0500000_29.l1).save();
            ((Canvas) aLambdaS37S0500000_29.l1).restore();
            ((Function1) aLambdaS37S0500000_29.l0).invoke((Bitmap) aLambdaS37S0500000_29.l2);
            C540660L2f.LJI(bitmap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS37S0500000_29 aLambdaS37S0500000_29, Object obj) {
        long jLongValue;
        Integer num;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("template_id", ((Effect) aLambdaS37S0500000_29.l1).getEffectId());
        creativeMobEvent.appendParam("template_type", 1);
        creativeMobEvent.appendParam("template_name", ((Effect) aLambdaS37S0500000_29.l1).getName());
        Long l = (Long) aLambdaS37S0500000_29.l0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        creativeMobEvent.appendParam("total", jLongValue);
        creativeMobEvent.appendParam("call_from", ((ADVEditLogStickerDownloadObserver) aLambdaS37S0500000_29.l4).LIZ);
        creativeMobEvent.appendParam("success", 0);
        creativeMobEvent.appendParam("from_prefetch", ((C701120RVj) aLambdaS37S0500000_29.l3).LIZIZ ? 1 : 0);
        creativeMobEvent.appendParam("effect_provider", ((Effect) aLambdaS37S0500000_29.l1).getProvider());
        creativeMobEvent.appendParam("model_names", ((Effect) aLambdaS37S0500000_29.l1).getModelNames());
        ((ADVEditLogStickerDownloadObserver) aLambdaS37S0500000_29.l4).LIZLLL(creativeMobEvent);
        C1357880lKZ c1357880lKZ = (C1357880lKZ) aLambdaS37S0500000_29.l2;
        String str = null;
        if (c1357880lKZ != null) {
            num = c1357880lKZ.LIZ;
        } else {
            num = null;
        }
        creativeMobEvent.appendParam("error_code", num);
        C1357880lKZ c1357880lKZ2 = (C1357880lKZ) aLambdaS37S0500000_29.l2;
        if (c1357880lKZ2 != null) {
            str = c1357880lKZ2.LIZIZ;
        }
        creativeMobEvent.appendParam("error_msg", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS37S0500000_29 aLambdaS37S0500000_29, Object obj) {
        int iIntValue;
        String str;
        Integer num;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", "effect");
        creativeMobEvent.appendParam("duration", (Long) aLambdaS37S0500000_29.l0);
        creativeMobEvent.appendParam("status", 1);
        creativeMobEvent.appendParam("resource_id", ((Effect) aLambdaS37S0500000_29.l1).getEffectId());
        creativeMobEvent.appendParam("error_domain", EffectPlatformFactory.LIZ().getHosts().get(0));
        C1357880lKZ c1357880lKZ = (C1357880lKZ) aLambdaS37S0500000_29.l2;
        if (c1357880lKZ != null && (num = c1357880lKZ.LIZ) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 10080824;
        }
        creativeMobEvent.appendParam("error_code", iIntValue);
        C1357880lKZ c1357880lKZ2 = (C1357880lKZ) aLambdaS37S0500000_29.l2;
        if (c1357880lKZ2 == null || (str = c1357880lKZ2.LIZIZ) == null) {
            str = "default error msg";
        }
        creativeMobEvent.appendParam("error_msg", str);
        creativeMobEvent.appendParam("from", ((EditLogStickerDownloadObserver) aLambdaS37S0500000_29.l4).LIZ);
        creativeMobEvent.appendParam("is_auto_download", Boolean.valueOf(((C701120RVj) aLambdaS37S0500000_29.l3).LIZIZ));
        ((EditLogStickerDownloadObserver) aLambdaS37S0500000_29.l4).LIZLLL(creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS37S0500000_29(Map map, Map<String, String> map2, Function1<? super C1680090tiG, Unit> function1, SeriesRefreshVM seriesRefreshVM, Aweme aweme, FeedParam feedParam) {
        super(1);
        this.$t = feedParam;
        this.l1 = map;
        this.l3 = map2;
        this.l4 = function1;
        this.l0 = seriesRefreshVM;
        this.l2 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0500000_29(OSeekbarConfig oSeekbarConfig, PreviewSeekBarPresenter previewSeekBarPresenter, C2337208z1 c2337208z1, UniOSeekBar uniOSeekBar, C1400110mQg c1400110mQg, int i) {
        super(1);
        this.$t = i;
        this.l0 = oSeekbarConfig;
        this.l4 = previewSeekBarPresenter;
        this.l3 = c2337208z1;
        this.l1 = uniOSeekBar;
        this.l2 = c1400110mQg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS37S0500000_29(C1394690mHw c1394690mHw, C1394690mHw c1394690mHw2, Bitmap bitmap, Canvas canvas, Function1<? super Bitmap, Unit> function1, Bitmap bitmap2) {
        super(1);
        this.$t = bitmap2;
        this.l4 = c1394690mHw;
        this.l3 = c1394690mHw2;
        this.l1 = bitmap;
        this.l0 = canvas;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0500000_29(Long l, Effect effect, C1357880lKZ c1357880lKZ, EditLogStickerDownloadObserver editLogStickerDownloadObserver, C701120RVj c701120RVj, int i) {
        super(1);
        this.$t = i;
        this.l0 = l;
        this.l1 = effect;
        this.l2 = c1357880lKZ;
        this.l4 = editLogStickerDownloadObserver;
        this.l3 = c701120RVj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0500000_29(Effect effect, Long l, ADVEditLogStickerDownloadObserver aDVEditLogStickerDownloadObserver, C701120RVj c701120RVj, C1357880lKZ c1357880lKZ, int i) {
        super(1);
        this.$t = i;
        this.l1 = effect;
        this.l0 = l;
        this.l4 = aDVEditLogStickerDownloadObserver;
        this.l3 = c701120RVj;
        this.l2 = c1357880lKZ;
    }
}
