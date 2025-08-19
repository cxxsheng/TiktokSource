package kotlin.jvm.internal;

import X.C765800TuB;
import android.content.Intent;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverElementBean;
import com.ss.android.ugc.aweme.property.CoverAutoCutFrameExp;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterReeditData;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.PickFrameScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.view.NewChooseVideoCoverView;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public class ALambdaS207S0101000_18 extends Lambda implements Function3 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S0101000_18(int i, PickFrameScene pickFrameScene, int i2) {
        super(3);
        this.$t = i2;
        this.i1 = i;
        this.l0 = pickFrameScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS207S0101000_18(int i, IAVPublishService.ReeditChapterCallback reeditChapterCallback, int i2) {
        super(3);
        this.$t = i2;
        this.i1 = i;
        this.l0 = reeditChapterCallback;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS207S0101000_18 aLambdaS207S0101000_18, Object obj, Object obj2, Object obj3) {
        Serializable serializableExtra;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        Intent intent = (Intent) obj3;
        if (iIntValue == aLambdaS207S0101000_18.i1) {
            if (intent != null) {
                serializableExtra = intent.getSerializableExtra("reedit_data");
            } else {
                serializableExtra = null;
            }
            ChapterReeditData chapterReeditData = (ChapterReeditData) serializableExtra;
            if (chapterReeditData == null) {
                IAVPublishService.ReeditChapterCallback reeditChapterCallback = (IAVPublishService.ReeditChapterCallback) aLambdaS207S0101000_18.l0;
                if (reeditChapterCallback != null) {
                    reeditChapterCallback.onReedit(null, "", null, null, 0);
                }
            } else {
                IAVPublishService.ReeditChapterCallback reeditChapterCallback2 = (IAVPublishService.ReeditChapterCallback) aLambdaS207S0101000_18.l0;
                if (reeditChapterCallback2 != null) {
                    reeditChapterCallback2.onReedit(chapterReeditData.getChapterList(), chapterReeditData.getChapterAbstract(), Integer.valueOf(chapterReeditData.getChapterType()), chapterReeditData.getChapterBarColor(), iIntValue2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS207S0101000_18 aLambdaS207S0101000_18, Object obj, Object obj2, Object obj3) {
        boolean z;
        AspectRatio aspectRatio;
        RecommendCoverElementBean recommendCoverElementBean = (RecommendCoverElementBean) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(recommendCoverElementBean, "recommendCoverElementBean");
        final float timeStampMs = recommendCoverElementBean.getTimeStampMs() / aLambdaS207S0101000_18.i1;
        final NewChooseVideoCoverView newChooseVideoCoverView = ((PickFrameScene) aLambdaS207S0101000_18.l0).k;
        if (newChooseVideoCoverView != null) {
            if (newChooseVideoCoverView.getWidth() == 0) {
                TimonTransmit.android_view_View_post(newChooseVideoCoverView, new Runnable() { // from class: X.0U0O
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        newChooseVideoCoverView.LJ(timeStampMs, 0);
                    }
                });
            } else {
                newChooseVideoCoverView.LJ(timeStampMs, 0);
            }
        }
        if (zBooleanValue) {
            ((PickFrameScene) aLambdaS207S0101000_18.l0).LLLII(timeStampMs);
            ((PickFrameScene) aLambdaS207S0101000_18.l0).Q = true;
        }
        if (iIntValue == 0) {
            C765800TuB c765800TuBLLJLLIL = ((PickFrameScene) aLambdaS207S0101000_18.l0).LLJLLIL();
            c765800TuBLLJLLIL.getClass();
            c765800TuBLLJLLIL.LJFF = "recommend_default";
        } else {
            C765800TuB c765800TuBLLJLLIL2 = ((PickFrameScene) aLambdaS207S0101000_18.l0).LLJLLIL();
            c765800TuBLLJLLIL2.getClass();
            c765800TuBLLJLLIL2.LJFF = "recommend_pic";
        }
        if (CoverAutoCutFrameExp.LIZ()) {
            Object ratioAspect = recommendCoverElementBean.getRatioAspect();
            if ((ratioAspect instanceof AspectRatio) && (aspectRatio = (AspectRatio) ratioAspect) != null) {
                PickFrameScene pickFrameScene = (PickFrameScene) aLambdaS207S0101000_18.l0;
                AutoCutManager autoCutManager = AutoCutManager.LIZ;
                if (AutoCutManager.LIZIZ >= 0.0f) {
                    if (Math.abs(aspectRatio.getValue() - AutoCutManager.LIZIZ) < 0.01f) {
                        RectF cropRect = recommendCoverElementBean.getCropRect();
                        if (cropRect != null && (!cropRect.isEmpty())) {
                            pickFrameScene.LLJZIJLIL().O30(cropRect, false);
                            AutoCutManager.LJI(cropRect);
                        }
                    } else {
                        AutoCutManager.LJI(new RectF());
                        z = true;
                    }
                }
            }
            PickFrameScene.LLLILZJ((PickFrameScene) aLambdaS207S0101000_18.l0, timeStampMs, false, false, false, true, z, 12);
            PickFrameScene pickFrameScene2 = (PickFrameScene) aLambdaS207S0101000_18.l0;
            pickFrameScene2.I = true;
            pickFrameScene2.LLJLLIL().LIZLLL = true;
            return Unit.INSTANCE;
        }
        RectF cropRect2 = recommendCoverElementBean.getCropRect();
        if (cropRect2 != null && (!cropRect2.isEmpty())) {
            ((PickFrameScene) aLambdaS207S0101000_18.l0).LLJZIJLIL().O30(cropRect2, false);
            AutoCutManager autoCutManager2 = AutoCutManager.LIZ;
            AutoCutManager.LJI(cropRect2);
        }
        z = false;
        PickFrameScene.LLLILZJ((PickFrameScene) aLambdaS207S0101000_18.l0, timeStampMs, false, false, false, true, z, 12);
        PickFrameScene pickFrameScene22 = (PickFrameScene) aLambdaS207S0101000_18.l0;
        pickFrameScene22.I = true;
        pickFrameScene22.LLJLLIL().LIZLLL = true;
        return Unit.INSTANCE;
    }
}
