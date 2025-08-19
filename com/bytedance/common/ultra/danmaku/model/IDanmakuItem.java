package com.bytedance.common.ultra.danmaku.model;

import android.graphics.RectF;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.core.DanmakuTime;
import com.bytedance.common.ultra.danmaku.render.ILocator;
import com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.sync.Semaphore;

/* loaded from: classes14.dex */
public interface IDanmakuItem {
    void buildCache(DanmakuContext danmakuContext);

    void capture(RectF rectF, int i);

    long getDanmakuShowDuration();

    String getId();

    Semaphore getIdSemaphore();

    ILocator getLastLocator();

    ILocator getLocator();

    boolean getPosting();

    int getPriority();

    long getRealShowTime();

    long getRealShowUptimeMills();

    double getScore();

    boolean getShowOnSpecialLineIfNeed();

    long getShowTime();

    CharSequence getText();

    Function1<Boolean, Unit> getVisibleChangedCallback();

    boolean getWillExpire();

    float height();

    void invalidFilterAfterDismiss();

    boolean isDelete();

    boolean isFiltered();

    boolean isVisible();

    void layout(ILocator iLocator);

    void measure(DanmakuContext danmakuContext);

    boolean needFilter(int i);

    <Canvas> void onDraw(Canvas canvas, DanmakuContext danmakuContext, IDanmakuTheme.Mode mode);

    void position(DanmakuTime danmakuTime);

    void refreshLocator();

    void release();

    int renderLayer();

    void resetFilter(boolean z, int i);

    void setDanmakuShowDuration(long j);

    void setDelete(boolean z);

    void setPosting(boolean z);

    void setRealShowTime(long j);

    void setRealShowUptimeMills(long j);

    void setShowOnSpecialLineIfNeed(boolean z);

    void setVisible(boolean z);

    void setVisibleChangedCallback(Function1<? super Boolean, Unit> function1);

    float velocityInterpolatorValue();

    float width();

    /* loaded from: classes54.dex */
    public static final class DefaultImpls {
        @Deprecated(message = "Only for test")
        public static /* synthetic */ void getDanmakuShowDuration$annotations() {
        }

        @Deprecated(message = "Only for test")
        public static /* synthetic */ void getRealShowUptimeMills$annotations() {
        }

        public static /* synthetic */ void capture$default(IDanmakuItem iDanmakuItem, RectF rectF, int i, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    i = 0;
                }
                iDanmakuItem.capture(rectF, i);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: capture");
        }
    }
}
