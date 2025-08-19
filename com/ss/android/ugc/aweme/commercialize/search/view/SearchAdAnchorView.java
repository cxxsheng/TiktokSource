package com.ss.android.ugc.aweme.commercialize.search.view;

import X.C085A;
import X.C0XNL;
import X.C0YW0;
import X.C19779812Kj;
import X.C879620YVx;
import X.C879630YVy;
import X.C879640YVz;
import X.InterfaceC1572150quA;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdAnchorView;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAdAnchorView extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    private final DuxTextView getBottomText() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final SmartImageView getLeftImageView() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final DuxTextView getTopText() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    public static LightenImageRequestBuilder E1(C879630YVy c879630YVy) {
        List<String> list = c879630YVy.LIZ;
        if (list != null) {
            return Lighten.load(new BaseImageUrlModel(list));
        }
        Integer num = c879630YVy.LIZIZ;
        if (num != null) {
            Intrinsics.checkNotNull(num, "null cannot be cast to non-null type kotlin.Int");
            return Lighten.load(num.intValue());
        }
        return null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.v.sea210", "com_ss_android_ugc_aweme_commercialize_search_view_SearchAdAnchorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void I1(C879620YVx c879620YVx) {
        Drawable drawable = null;
        getLeftImageView().setImageDrawable(null);
        getLeftImageView().setVisibility(8);
        getTopText().setCompoundDrawables(null, null, null, null);
        getTopText().setText("");
        getTopText().setVisibility(8);
        getBottomText().setCompoundDrawables(null, null, null, null);
        getBottomText().setText("");
        getBottomText().setVisibility(8);
        if (c879620YVx == null) {
            return;
        }
        if (c879620YVx.LJI == null && c879620YVx.LJII == null && c879620YVx.LJIIIIZZ == null) {
            return;
        }
        setPadding(c879620YVx.LIZJ, c879620YVx.LIZLLL, c879620YVx.LJ, c879620YVx.LJFF);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, c879620YVx.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(c879620YVx, 1688));
        Integer num = c879620YVx.LIZ;
        if (num != null) {
            setBackgroundColor(num.intValue());
        }
        C879640YVz c879640YVz = c879620YVx.LJI;
        if (c879640YVz != null) {
            getLeftImageView();
            getLeftImageView().setVisibility(0);
            ViewGroup.LayoutParams layoutParams = getLeftImageView().getLayoutParams();
            Integer num2 = c879640YVz.LIZIZ;
            if (num2 != null) {
                layoutParams.width = num2.intValue();
            }
            Integer num3 = c879640YVz.LIZJ;
            if (num3 != null) {
                layoutParams.height = num3.intValue();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getLeftImageView(), layoutParams);
            Integer num4 = c879640YVz.LIZLLL;
            if (num4 != null) {
                drawable = ContextCompat.getDrawable(getContext(), num4.intValue());
            }
            List<String> list = c879640YVz.LIZ;
            if (list != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
                lightenImageRequestBuilderLoad.into(getLeftImageView());
                lightenImageRequestBuilderLoad.LJIJJ = drawable;
                lightenImageRequestBuilderLoad.display();
            } else {
                getLeftImageView().setImageDrawable(drawable);
            }
        }
        C0YW0 c0yw0 = c879620YVx.LJII;
        if (c0yw0 != null) {
            H1(c0yw0, getTopText());
        }
        C0YW0 c0yw02 = c879620YVx.LJIIIIZZ;
        if (c0yw02 != null) {
            H1(c0yw02, getBottomText());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchAdAnchorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D1(BitmapDrawable bitmapDrawable, C879630YVy c879630YVy) {
        Integer num;
        bitmapDrawable.setBounds(0, 0, c879630YVy.LIZJ, c879630YVy.LIZLLL);
        if (c879630YVy.LJ != null && c879630YVy.LJFF != null) {
            DrawableCompat.wrap(bitmapDrawable);
            Drawable drawableMutate = bitmapDrawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
            if (interfaceC1572150quALIZ != null && interfaceC1572150quALIZ.isNightMode()) {
                num = c879630YVy.LJFF;
            } else {
                num = c879630YVy.LJ;
            }
            try {
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), num.intValue()));
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.v.sea210", "adjdra1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void H1(C0YW0 c0yw0, final DuxTextView duxTextView) {
        int iIntValue;
        float fIntValue;
        LightenImageRequestBuilder lightenImageRequestBuilderE1;
        LightenImageRequestBuilder lightenImageRequestBuilderE12;
        duxTextView.setVisibility(0);
        duxTextView.setText(c0yw0.LIZ);
        Context context = getContext();
        Integer num = c0yw0.LIZIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.color.__res_0x7f0601ae;
        }
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, iIntValue));
        Integer num2 = c0yw0.LIZJ;
        if (num2 != null) {
            fIntValue = num2.intValue();
        } else {
            fIntValue = 11.0f;
        }
        duxTextView.setTextSize(2, fIntValue);
        final C879630YVy c879630YVy = c0yw0.LIZLLL;
        final C879630YVy c879630YVy2 = c0yw0.LJ;
        if (c879630YVy != null && (lightenImageRequestBuilderE12 = E1(c879630YVy)) != null) {
            lightenImageRequestBuilderE12.with(getContext());
            lightenImageRequestBuilderE12.loadBitmap(new DummyImageLoadListener() { // from class: X.0YW1
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    String message;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("img load fail ");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    AdALogHelper.LJIIIIZZ("SearchAdAnchorView", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    Drawable[] compoundDrawables = duxTextView.getCompoundDrawables();
                    Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
                    DuxTextView duxTextView2 = duxTextView;
                    SearchAdAnchorView searchAdAnchorView = this;
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(this.getResources(), bitmap);
                    searchAdAnchorView.D1(bitmapDrawable, c879630YVy);
                    duxTextView2.setCompoundDrawables(bitmapDrawable, compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
                }
            });
        }
        if (c879630YVy2 != null && (lightenImageRequestBuilderE1 = E1(c879630YVy2)) != null) {
            lightenImageRequestBuilderE1.with(getContext());
            lightenImageRequestBuilderE1.loadBitmap(new DummyImageLoadListener() { // from class: X.0YW2
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    String message;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("img load fail ");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    AdALogHelper.LJIIIIZZ("SearchAdAnchorView", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    Drawable[] compoundDrawables = duxTextView.getCompoundDrawables();
                    Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
                    DuxTextView duxTextView2 = duxTextView;
                    Drawable drawable = compoundDrawables[0];
                    Drawable drawable2 = compoundDrawables[1];
                    SearchAdAnchorView searchAdAnchorView = this;
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(this.getResources(), bitmap);
                    searchAdAnchorView.D1(bitmapDrawable, c879630YVy2);
                    duxTextView2.setCompoundDrawables(drawable, drawable2, bitmapDrawable, compoundDrawables[3]);
                }
            });
        }
        duxTextView.setCompoundDrawablePadding((int) C085A.LIZIZ(4));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdAnchorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 155));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 156));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 154));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0606, this);
    }
}
