package com.dragon.reader.lib.support.gesture;

import android.graphics.PointF;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.interfaces.IFrameClickListener;
import com.dragon.reader.lib.model.TurnPageBlockArgs;
import com.dragon.reader.lib.model.TurnPageByUserArgs;
import com.dragon.reader.lib.pager.Direction;
import com.dragon.reader.lib.pager.FramePager;
import com.dragon.reader.lib.pager.OnFrameClickInterceptor;
import com.dragon.reader.lib.pager.PagerClickArgs;
import com.dragon.reader.lib.util.ReaderLog;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class DefaultFrameClickListener implements IFrameClickListener {
    public final float LIZ;
    public final OnFrameClickInterceptor LIZIZ;

    public DefaultFrameClickListener() {
        this(null);
    }

    public DefaultFrameClickListener(OnFrameClickInterceptor onFrameClickInterceptor) {
        this.LIZIZ = onFrameClickInterceptor;
        this.LIZ = 0.33333334f;
    }

    public final void LIZIZ(PagerClickArgs pagerClickArgs) {
        ReaderLog.op("onMiddleClick", new Object[0]);
        OnFrameClickInterceptor onFrameClickInterceptor = this.LIZIZ;
        if (onFrameClickInterceptor != null && onFrameClickInterceptor.onInterceptMiddleClick(pagerClickArgs)) {
            return;
        }
        FramePager pager = pagerClickArgs.getPager();
        Intrinsics.checkExpressionValueIsNotNull(pager, "args.pager");
        pager.getController().getClient().b.LIZJ();
    }

    @Override // com.dragon.reader.lib.interfaces.IFrameClickListener
    public final void LIZ(PagerClickArgs pagerClickArgs) {
        PointF clickPoint = pagerClickArgs.LIZ();
        FramePager pager = pagerClickArgs.getPager();
        Intrinsics.checkExpressionValueIsNotNull(pager, "clickArgs.pager");
        int measuredWidth = pager.getMeasuredWidth();
        FramePager pager2 = pagerClickArgs.getPager();
        Intrinsics.checkExpressionValueIsNotNull(pager2, "clickArgs.pager");
        int measuredHeight = pager2.getMeasuredHeight();
        FramePager pager3 = pagerClickArgs.getPager();
        Intrinsics.checkExpressionValueIsNotNull(pager3, "clickArgs.pager");
        int pageTurnMode = pager3.getPageTurnMode();
        if (pageTurnMode == 4) {
            Intrinsics.checkExpressionValueIsNotNull(clickPoint, "clickPoint");
            float f = measuredHeight / 20.0f;
            float f2 = 6 * f;
            float f3 = f * 13;
            float f4 = clickPoint.y;
            if (f2 < f4 && f4 < f3) {
                LIZIZ(pagerClickArgs);
                return;
            } else if (f4 < f2) {
                LIZLLL(pagerClickArgs);
                return;
            } else {
                if (f4 <= f3) {
                    return;
                }
                LIZJ(pagerClickArgs);
                return;
            }
        }
        if (pageTurnMode == 5) {
            LIZIZ(pagerClickArgs);
            return;
        }
        float f5 = measuredWidth;
        float f6 = this.LIZ * f5;
        float f7 = clickPoint.x;
        if (f7 < f6) {
            LIZLLL(pagerClickArgs);
        } else if (f7 < f5 - f6) {
            LIZIZ(pagerClickArgs);
        } else {
            LIZJ(pagerClickArgs);
        }
    }

    public final void LIZJ(PagerClickArgs pagerClickArgs) {
        ReaderLog.op("onNextClick", new Object[0]);
        OnFrameClickInterceptor onFrameClickInterceptor = this.LIZIZ;
        if (onFrameClickInterceptor != null && onFrameClickInterceptor.onInterceptNextClick(pagerClickArgs)) {
            return;
        }
        FramePager pager = pagerClickArgs.getPager();
        Intrinsics.checkExpressionValueIsNotNull(pager, "args.pager");
        ReaderClient client = pager.getController().getClient();
        FramePager pager2 = pagerClickArgs.getPager();
        Intrinsics.checkExpressionValueIsNotNull(pager2, "args.pager");
        Triple<Object, Direction, Boolean> tripleIsOperationBlocked = pager2.getController().isOperationBlocked(Direction.NEXT);
        Object first = tripleIsOperationBlocked.getFirst();
        tripleIsOperationBlocked.getSecond();
        if (tripleIsOperationBlocked.getThird().booleanValue() && first != null) {
            client.getRawDataObservable().dispatch(new TurnPageBlockArgs(first));
        } else {
            if (client.b.LIZLLL(pagerClickArgs)) {
                return;
            }
            client.getRawDataObservable().dispatch(new TurnPageByUserArgs(TurnPageByUserArgs.TYPE.CLICK_NEXT));
            pagerClickArgs.getPager().moveToNext();
        }
    }

    public final void LIZLLL(PagerClickArgs pagerClickArgs) {
        ReaderLog.op("onPreviousClick", new Object[0]);
        OnFrameClickInterceptor onFrameClickInterceptor = this.LIZIZ;
        if (onFrameClickInterceptor != null && onFrameClickInterceptor.onInterceptPreviousClick(pagerClickArgs)) {
            return;
        }
        FramePager pager = pagerClickArgs.getPager();
        Intrinsics.checkExpressionValueIsNotNull(pager, "args.pager");
        ReaderClient client = pager.getController().getClient();
        FramePager pager2 = pagerClickArgs.getPager();
        Intrinsics.checkExpressionValueIsNotNull(pager2, "args.pager");
        Triple<Object, Direction, Boolean> tripleIsOperationBlocked = pager2.getController().isOperationBlocked(Direction.PREVIOUS);
        Object first = tripleIsOperationBlocked.getFirst();
        tripleIsOperationBlocked.getSecond();
        if (tripleIsOperationBlocked.getThird().booleanValue() && first != null) {
            client.getRawDataObservable().dispatch(new TurnPageBlockArgs(first));
            return;
        }
        client.b.LIZIZ();
        client.getRawDataObservable().dispatch(new TurnPageByUserArgs(TurnPageByUserArgs.TYPE.CLICK_PRE));
        pagerClickArgs.getPager().moveToPrevious();
    }
}
