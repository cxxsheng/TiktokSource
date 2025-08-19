package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0XNL;
import X.C1105804Eb;
import X.InterfaceC1225050hsK;
import X.InterfaceC699930RQu;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;

/* loaded from: classes20.dex */
public class EffectChooseVideoCoverView extends FrameLayout implements View.OnTouchListener {
    public int a;
    public RecyclerView b;
    public C1105804Eb c;
    public float d;
    public float e;
    public View f;
    public View g;
    public FrameLayout.LayoutParams h;
    public FrameLayout.LayoutParams i;
    public final int j;
    public final int k;

    public void setOnScrollListener(InterfaceC1225050hsK interfaceC1225050hsK) {
    }

    public int getCoverSize() {
        return this.a;
    }

    public int getFrameHeight() {
        return this.k;
    }

    public int getFrameWidth() {
        return this.j;
    }

    public RecyclerView.Adapter getAdapter() {
        return this.b.getAdapter();
    }

    public float getOneThumbWidth() {
        return this.c.getMeasuredWidth();
    }

    public float getOneThumbHeight() {
        return this.c.getHeight() - (UIUtils.dip2Px(getContext(), 2.0f) * 2.0f);
    }

    public void setCoverSize(int i) {
        this.a = i;
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        this.b.setAdapter(adapter);
    }

    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        this.b.setLayoutManager(layoutManager);
    }

    public final void LIZ(float f) {
        FrameLayout.LayoutParams layoutParams = this.h;
        layoutParams.width = (int) (f - 0.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams);
        this.i.width = (int) ((getMeasuredWidth() - f) + this.c.getWidth());
        this.g.setX(f + this.c.getWidth());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, this.i);
    }

    public final void LIZJ(MotionEvent motionEvent) {
        float fLIZIZ = LIZIZ(motionEvent);
        this.c.animate().x(fLIZIZ).y(this.c.getY()).setDuration(0L).start();
        LIZ(fLIZIZ);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.EffectChooseVideoCoverView", "com_ss_android_ugc_aweme_shortvideo_ui_EffectChooseVideoCoverView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setVideoCoverFrameView(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int oneThumbWidth = (int) getOneThumbWidth();
        int oneThumbHeight = (int) getOneThumbHeight();
        int i = height * oneThumbWidth;
        int i2 = width * oneThumbHeight;
        if (i > i2) {
            oneThumbWidth = i2 / height;
        } else {
            oneThumbHeight = i / width;
        }
        this.c.setImageBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, oneThumbWidth, oneThumbHeight, true));
    }

    public final float LIZIZ(MotionEvent motionEvent) {
        this.d = ((View) getParent()).getPaddingLeft();
        this.e = getPaddingLeft();
        float rawX = (this.e + (motionEvent.getRawX() - this.d)) - (this.c.getWidth() / 2.0f);
        if (rawX > this.c.getWidth() * (this.a - 1)) {
            rawX = this.c.getWidth() * (this.a - 1);
        }
        if (rawX < 0.0f) {
            return 0.0f;
        }
        return rawX;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        LIZ(this.c.getX());
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        String str = (String) view.getTag();
        if (str == null) {
            return false;
        }
        if (str.equals("tag_VideoCoverFrameView")) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        LIZJ(motionEvent);
                    }
                    return true;
                }
                LIZIZ(motionEvent);
                return true;
            }
            LIZIZ(motionEvent);
            return true;
        }
        if (str.equals("tag_RecyclerView")) {
            int action2 = motionEvent.getAction();
            if (action2 != 0) {
                if (action2 == 1) {
                    LIZJ(motionEvent);
                    LIZIZ(motionEvent);
                }
                return true;
            }
            LIZIZ(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public EffectChooseVideoCoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = 7;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = new StringBuilder("VEEffectHelper->ChooseVideoCoverView.<init>3: ");
        sb.append(attributeSet != null);
        interfaceC699930RQuLJFF.d(sb.toString());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040454, R.attr.__res_0x7f040498, R.attr.__res_0x7f040499, R.attr.__res_0x7f04060b, R.attr.__res_0x7f04060e, R.attr.__res_0x7f040829, R.attr.__res_0x7f04090b, R.attr.__res_0x7f04090c, R.attr.__res_0x7f04094b, R.attr.__res_0x7f040a00, R.attr.__res_0x7f040c36, R.attr.__res_0x7f040c5f, R.attr.__res_0x7f040cf5});
            int iRound = Math.round(typedArrayObtainStyledAttributes.getDimension(4, 0.0f));
            this.j = iRound;
            int iRound2 = Math.round(typedArrayObtainStyledAttributes.getDimension(3, 0.0f));
            this.k = iRound2;
            CukaieManifest.LJFF().d("VEEffectHelper->ChooseVideoCoverView.<init>4: " + iRound + ", " + iRound2);
            typedArrayObtainStyledAttributes.recycle();
        }
        RecyclerView recyclerView = new RecyclerView(context);
        this.b = recyclerView;
        recyclerView.setTag("tag_RecyclerView");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.b, this);
        addView(this.b, new FrameLayout.LayoutParams(-1, -1));
        C1105804Eb c1105804Eb = new C1105804Eb(context);
        this.c = c1105804Eb;
        c1105804Eb.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.c.setStrokeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c03));
        this.c.setTag("tag_VideoCoverFrameView");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.c, this);
        addView(this.c, new FrameLayout.LayoutParams(-1, -1));
        this.f = new View(context);
        this.h = new FrameLayout.LayoutParams(-1, -1);
        this.f.setBackgroundResource(R.drawable.__res_0x7f080a9c);
        this.g = new View(context);
        this.i = new FrameLayout.LayoutParams(-1, -1);
        this.g.setBackgroundResource(R.drawable.__res_0x7f080a9c);
        CukaieManifest.LJFF().d("VEEffectHelper->ChooseVideoCoverView.<init>2");
    }
}
