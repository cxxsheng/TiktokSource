package kotlin.jvm.internal;

import X.C1771850w6G;
import X.C505100Jkf;
import X.InterfaceC534120KqN;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import bytekn.foundation.logger.Log;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.closefriends.impls.MomentPublishFinishMainBugfixSetting;
import com.ss.android.ugc.aweme.services.composer.common.CallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.CanvasDsl;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallbackDsl;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.composer.slabs.HashTagMarker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.TextSticker;
import com.ss.android.ugc.aweme.services.video.ISicilyCacheManager;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.SicilyCacheManagerImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS16S1101000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S1101000_12 aLambdaS16S1101000_12, Object obj) {
        InterfaceC534120KqN it = (InterfaceC534120KqN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onQueryMessage((List) aLambdaS16S1101000_12.l1, aLambdaS16S1101000_12.i2, aLambdaS16S1101000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS16S1101000_12 aLambdaS16S1101000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.silentPublishCallback(new ALambdaS16S1101000_12(aLambdaS16S1101000_12.i2, aLambdaS16S1101000_12.s0, (PublishModel) aLambdaS16S1101000_12.l1, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS16S1101000_12 aLambdaS16S1101000_12, Object obj) {
        SilentPublishCallbackDsl silentPublishCallback = (SilentPublishCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(silentPublishCallback, "$this$silentPublishCallback");
        silentPublishCallback.onIntent(new ALambdaS16S1101000_12(aLambdaS16S1101000_12.i2, aLambdaS16S1101000_12.s0, (PublishModel) aLambdaS16S1101000_12.l1, 3));
        silentPublishCallback.onPublish(AFLambdaS365S0000000_12.get$arr$(184));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS16S1101000_12 aLambdaS16S1101000_12, Object obj) {
        HashTagMarker hashtagMarker = (HashTagMarker) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setStart(aLambdaS16S1101000_12.i2);
        hashtagMarker.setEnd(hashtagMarker.getStart() + aLambdaS16S1101000_12.s0.length());
        hashtagMarker.setName((String) ((Ref.ObjectRef) aLambdaS16S1101000_12.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S1101000_12 aLambdaS16S1101000_12, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("lynx_card_nums", String.valueOf(((Number) ((Pair) aLambdaS16S1101000_12.l1).getFirst()).intValue()));
        it.put("native_card_nums", String.valueOf(((Number) ((Pair) aLambdaS16S1101000_12.l1).getSecond()).intValue()));
        it.put("fmp_card_tags", aLambdaS16S1101000_12.s0);
        it.put("fmp_card_tags_scene", String.valueOf(aLambdaS16S1101000_12.i2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S1101000_12 aLambdaS16S1101000_12, Object obj) {
        int iIntValue;
        CanvasDsl canvas = (CanvasDsl) obj;
        Intrinsics.checkNotNullParameter(canvas, "$this$canvas");
        canvas.setType(7);
        canvas.setDuration(Float.valueOf(aLambdaS16S1101000_12.i2));
        Integer canvasWidth = ((IMomentPublishModel) aLambdaS16S1101000_12.l1).getCanvasWidth();
        int iIntValue2 = 1080;
        if (canvasWidth != null) {
            iIntValue = canvasWidth.intValue();
        } else {
            iIntValue = 1080;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer canvasHeight = ((IMomentPublishModel) aLambdaS16S1101000_12.l1).getCanvasHeight();
        if (canvasHeight != null) {
            iIntValue2 = canvasHeight.intValue();
        }
        canvas.setSize(new Pair<>(numValueOf, Integer.valueOf(iIntValue2)));
        canvas.gesture(AFLambdaS365S0000000_12.get$arr$(182));
        canvas.segment(new ALambdaS13S1001000_12(aLambdaS16S1101000_12.s0, aLambdaS16S1101000_12.i2, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS16S1101000_12 aLambdaS16S1101000_12, Object obj) {
        Application application;
        Intent it = (Intent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.putExtra("origin", aLambdaS16S1101000_12.i2);
        it.putExtra("extra_plus_icon_type", aLambdaS16S1101000_12.s0);
        C1771850w6G.LJI("MomentPublishService", "EditComposer real publish task on compose done");
        PublishModel publishModel = null;
        if (((Boolean) MomentPublishFinishMainBugfixSetting.LIZ.getValue()).booleanValue()) {
            PublishNoLandingStack publishNoLandingStack = PublishNoLandingStack.Companion.getPublishNoLandingStack(null);
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity != null && (application = validTopActivity.getApplication()) != null) {
                application.unregisterActivityLifecycleCallbacks(C505100Jkf.LIZ);
            }
            it.putExtra("extra_publish_no_landing_stack", publishNoLandingStack);
        }
        PublishModel publishModel2 = (PublishModel) aLambdaS16S1101000_12.l1;
        if (publishModel2 instanceof Serializable) {
            publishModel = publishModel2;
        }
        it.putExtra("extra_publish_model", (Serializable) publishModel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS16S1101000_12 aLambdaS16S1101000_12, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("lynx_card_nums", String.valueOf(((Number) ((Pair) aLambdaS16S1101000_12.l1).getFirst()).intValue()));
        it.put("native_card_nums", String.valueOf(((Number) ((Pair) aLambdaS16S1101000_12.l1).getSecond()).intValue()));
        it.put("fmp_card_tags", aLambdaS16S1101000_12.s0);
        it.put("fmp_card_tags_scene", String.valueOf(aLambdaS16S1101000_12.i2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS16S1101000_12 aLambdaS16S1101000_12, Object obj) {
        ISicilyCacheManager.SicilyAnchorResponse sicilyAnchorResponse = (ISicilyCacheManager.SicilyAnchorResponse) obj;
        if (sicilyAnchorResponse != null && StringExtKt.isNotNullOrEmpty(sicilyAnchorResponse.getEffectName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aLambdaS16S1101000_12.s0);
            sb.append(" | ");
            sb.append(sicilyAnchorResponse.getEffectName());
            String strRelease = StringBuilderCache.release(sb);
            ((SicilyCacheManagerImpl) aLambdaS16S1101000_12.l1).LIZ.put(Integer.valueOf(aLambdaS16S1101000_12.i2), strRelease);
            Log log = Log.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("缓存数据 正式: ");
            sb2.append(strRelease);
            sb2.append(", cacheKey: ");
            sb2.append(aLambdaS16S1101000_12.i2);
            log.d("dqannn", StringBuilderCache.release(sb2));
            ISicilyCacheManager.LazyNotifier lazyNotifierRemove = ((SicilyCacheManagerImpl) aLambdaS16S1101000_12.l1).LIZIZ.remove(Integer.valueOf(aLambdaS16S1101000_12.i2));
            if (lazyNotifierRemove != null) {
                lazyNotifierRemove.onAnchorInfoLoaded(strRelease);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS16S1101000_12 aLambdaS16S1101000_12, Object obj) {
        TextSticker textSticker = (TextSticker) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        String str = aLambdaS16S1101000_12.s0;
        Intrinsics.checkNotNull(str);
        textSticker.setText(str);
        textSticker.setEndTime(aLambdaS16S1101000_12.i2);
        textSticker.setAlign(2);
        textSticker.setFontSize(UnitUtils.px2sp(UnitUtils.dp2px(24.0d)));
        textSticker.setScale(1.0f);
        textSticker.setOffset(new Pair<>(Float.valueOf(0.5f), Float.valueOf(0.7f)));
        textSticker.setTextColor(-1);
        textSticker.setFontType("");
        textSticker.setMode(1);
        textSticker.setMaxWidth(ScreenUtils.getScreenWidth((Context) aLambdaS16S1101000_12.l1) - UnitUtils.dp2px(96.0d));
        textSticker.setInteract(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1101000_12(int i, String str, PublishModel publishModel, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.s0 = str;
        this.l1 = publishModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1101000_12(int i, IMomentPublishModel iMomentPublishModel, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = iMomentPublishModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1101000_12(int i, int i2, String str, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.i2 = i;
        this.s0 = i2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1101000_12(Pair pair, Pair<Integer, Integer> pair2, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = pair;
        this.s0 = pair2;
        this.i2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1101000_12(List list, List<Message> list2, int i, String str) {
        super(1);
        this.$t = str;
        this.l1 = list;
        this.i2 = list2;
        this.s0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1101000_12(String str, int i, Context context, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1101000_12(String str, SicilyCacheManagerImpl sicilyCacheManagerImpl, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = sicilyCacheManagerImpl;
        this.i2 = i;
    }
}
