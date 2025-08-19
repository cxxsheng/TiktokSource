package com.ss.android.ugc.aweme.bullet.reader;

import X.C0XNL;
import X.C2213208f1;
import X.C2218071Bko;
import X.C2218281Bl9;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.dragon.reader.lib.pager.FramePager;
import com.dragon.reader.lib.parserlevel.model.page.EmptyPage;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.util.ReaderUtils;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeFromServer;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class SearchFramePager extends FramePager {

    /* renamed from: t, reason: collision with root package name */
    public float f8784t;

    @Override // com.dragon.reader.lib.pager.FramePager
    public final void drawTopBar(Canvas canvas) {
        String strLIZJ;
        super.drawTopBar(canvas);
        if (NovelTranscodeFromServer.LIZ()) {
            int i = this.d;
            if ((i != 4 && i != 5) || canvas == null) {
                return;
            }
            float f = this.mTitleMarginStart;
            float concaveHeight = this.mTitleMarginTop + getConcaveHeight();
            Paint paint = this.topBarPaint;
            float fLJI = ReaderUtils.LJI(getContext(), 11.0f);
            int width = canvas.getWidth() - (this.mTitleMarginStart * 2);
            String str = C2218281Bl9.LJJIJIIJIL;
            if (str != null) {
                strLIZJ = C2218071Bko.LIZJ(str);
            } else {
                strLIZJ = null;
            }
            C2213208f1.LIZ(canvas, f, concaveHeight, paint, fLJI, width, strLIZJ);
        }
    }

    @Override // com.dragon.reader.lib.pager.FramePager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        Integer numValueOf;
        IDragonPage previousData;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                this.f8784t = motionEvent.getX();
            } else {
                zOnTouchEvent = true;
                if (numValueOf.intValue() != 1 || getController().getClient().getReaderConfig().getPageTurnMode() == 4) {
                    zOnTouchEvent = super.onTouchEvent(motionEvent);
                } else {
                    float x = motionEvent.getX();
                    float f = this.f8784t;
                    if (x > f && x - f > 50.0f && ((previousData = getController().getPreviousData(getController().getRealCurrentPageData())) == null || (previousData instanceof EmptyPage))) {
                        this.mController.getClient().getRawDataObservable().dispatch(new Object() { // from class: X.1BjA
                        });
                    }
                }
            }
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.rea1.SearchFramePager", "com_ss_android_ugc_aweme_bullet_reader_SearchFramePager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFramePager(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }
}
