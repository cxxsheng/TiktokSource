package com.ss.android.ugc.aweme.im.sdk.providedservices;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes29.dex */
public class ImplService implements IImplService {
    public static ImplService sInstance;

    @Override // com.ss.android.ugc.aweme.im.sdk.providedservices.IImplService
    public boolean enableMediaRecord() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.providedservices.IImplService
    public boolean enableSendEmoji() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.providedservices.IImplService
    public boolean enableSendVoice() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.providedservices.IImplService
    public boolean isMtCase() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.providedservices.IImplService
    public boolean needAwemeMsgShowFollow() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.providedservices.IImplService
    public boolean needSessionListShowMore() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.providedservices.IImplService
    public void setTitleStyle(TextView textView) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.providedservices.IImplService
    public void setupStatusBar(Activity activity) {
    }

    public static ImplService inst() {
        if (sInstance == null) {
            synchronized (ImplService.class) {
                if (sInstance == null) {
                    sInstance = new ImplService();
                }
            }
        }
        return sInstance;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.providedservices.IImplService
    public RecyclerView.ItemDecoration getItemDecoration(Context context) throws Resources.NotFoundException {
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0610a3);
        final int iDip2Px = (int) UIUtils.dip2Px(context, 0.5f);
        return new RecyclerView.ItemDecoration(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, iDip2Px) { // from class: X.08la
            public final boolean a;
            public final int b;
            public int c;
            public final int d;
            public final Paint e;
            public final Rect f = new Rect();

            {
                this.a = true;
                this.d = 10;
                Paint paint = new Paint(1);
                this.e = paint;
                paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                this.c = 1;
                this.b = iDip2Px;
                this.d = 0;
                this.a = true;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
                int height;
                int paddingTop;
                int width;
                int paddingLeft;
                if (recyclerView.getLayoutManager() == null) {
                    return;
                }
                if (this.c == 1) {
                    canvas.save();
                    if (recyclerView.getClipToPadding()) {
                        paddingLeft = recyclerView.getPaddingLeft();
                        width = recyclerView.getWidth() - recyclerView.getPaddingRight();
                        canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
                    } else {
                        width = recyclerView.getWidth();
                        paddingLeft = 0;
                    }
                    int childCount = recyclerView.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i);
                        recyclerView.getDecoratedBoundsWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this.f);
                        int iRound = this.f.bottom + Math.round(ViewCompat.getTranslationY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt));
                        int i2 = iRound - this.b;
                        int i3 = this.d;
                        canvas.drawRect(paddingLeft + i3, i2, width - i3, iRound, this.e);
                        if (i == 0 && this.a) {
                            canvas.drawRect(paddingLeft, this.f.top + Math.round(ViewCompat.getTranslationY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)), width, r7 + this.b, this.e);
                        }
                    }
                    canvas.restore();
                    return;
                }
                canvas.save();
                if (recyclerView.getClipToPadding()) {
                    paddingTop = recyclerView.getPaddingTop();
                    height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
                    canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
                } else {
                    height = recyclerView.getHeight();
                    paddingTop = 0;
                }
                int childCount2 = recyclerView.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i4);
                    recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, this.f);
                    int iRound2 = this.f.right + Math.round(ViewCompat.getTranslationX(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2));
                    int i5 = this.d;
                    canvas.drawRect(iRound2, paddingTop + i5, iRound2, height - i5, this.e);
                }
                canvas.restore();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int i;
                if (recyclerView.getLayoutManager().getPosition(view) == 0 && this.c == 1) {
                    i = this.b;
                } else {
                    i = 0;
                }
                if (this.c == 1) {
                    rect.set(0, i, 0, this.b);
                } else {
                    rect.set(0, i, 0, 0);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.providedservices.IImplService
    public void setupStatusBarWithHolder(Activity activity, View view) {
        StatusBarUtils.setTransparent(activity);
    }
}
