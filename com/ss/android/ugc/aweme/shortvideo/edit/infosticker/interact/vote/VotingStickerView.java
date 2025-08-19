package com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.vote;

import X.C0T36;
import X.C0XNL;
import X.C1218780hiD;
import X.C1218820hiH;
import X.C423810Gcq;
import X.C706770RhA;
import X.C842190Wu6;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.data.OptionsBean;
import com.ss.android.ugc.aweme.sticker.data.VoteStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class VotingStickerView extends FrameLayout {
    public Map<Integer, View> a;
    public Function1<? super Boolean, Unit> b;
    public LinearLayout c;
    public final List<C842190Wu6> d;
    public int e;
    public final ACListenerS40S0100000_2 f;

    public final Function1<Boolean, Unit> getOnItemChanged() {
        return this.b;
    }

    public final VoteEditText getVotingStickerTitleView() {
        return (VoteEditText) LIZ(R.id.hyr);
    }

    public final int getLastTouchedIndex() {
        C842190Wu6 next;
        Iterator<C842190Wu6> it = this.d.iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                long j = next.LIZIZ.b;
                do {
                    C842190Wu6 next2 = it.next();
                    long j2 = next2.LIZIZ.b;
                    if (j < j2) {
                        next = next2;
                        j = j2;
                    }
                } while (it.hasNext());
            }
        }
        C842190Wu6 c842190Wu6 = next;
        if (c842190Wu6 == null || System.currentTimeMillis() - c842190Wu6.LIZIZ.b >= 1000) {
            return 0;
        }
        return ((ArrayList) this.d).indexOf(c842190Wu6) + 1;
    }

    public final VoteStruct getVoteStruct() {
        VoteStruct voteStruct = new VoteStruct();
        voteStruct.setQuestion(((VoteEditText) LIZ(R.id.hyr)).getRealInput());
        List<C842190Wu6> list = this.d;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C842190Wu6 c842190Wu6 : list) {
            OptionsBean optionsBean = new OptionsBean();
            optionsBean.setPostOption(String.valueOf(c842190Wu6.LIZIZ.getText()));
            arrayList.add(optionsBean);
        }
        voteStruct.setOptions(arrayList);
        return voteStruct;
    }

    public final void LIZJ() {
        final VoteEditText voteEditText;
        ((VoteEditText) LIZ(R.id.hyr)).LIZ();
        VoteEditText voteEditText2 = (VoteEditText) LIZ(R.id.hyr);
        final EditText editText = (EditText) LIZ(R.id.hyr);
        int i = 0;
        CollectionsKt___CollectionsKt.getOrNull(this.d, 0);
        final Function1<? super Boolean, Unit> function1 = this.b;
        voteEditText2.addTextChangedListener(new TextWatcher(editText, function1) { // from class: X.0hiE
            public final EditText a;
            public final Function1<Boolean, Unit> b;

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                C1218780hiD.LIZIZ(3, this.a);
                C1218780hiD.LIZ = C1218780hiD.LIZ(this.a);
                Function1<Boolean, Unit> function12 = this.b;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
            }

            {
                Intrinsics.checkNotNullParameter(editText, "editText");
                this.a = editText;
                this.b = function1;
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                C1218780hiD.LIZJ(this.a, 10.0d);
            }
        });
        int size = ((ArrayList) this.d).size();
        while (i < size) {
            ((C842190Wu6) ((ArrayList) this.d).get(i)).LIZIZ.LIZ();
            VoteEditText voteEditText3 = ((C842190Wu6) ((ArrayList) this.d).get(i)).LIZIZ;
            final VoteEditText voteEditText4 = ((C842190Wu6) ((ArrayList) this.d).get(i)).LIZIZ;
            i++;
            C842190Wu6 c842190Wu6 = (C842190Wu6) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
            if (c842190Wu6 != null) {
                voteEditText = c842190Wu6.LIZIZ;
            } else {
                voteEditText = null;
            }
            final Function1<? super Boolean, Unit> function12 = this.b;
            voteEditText3.addTextChangedListener(new TextWatcher(voteEditText4, voteEditText, function12) { // from class: X.0hiG
                public final EditText a;
                public final EditText b;
                public final Function1<Boolean, Unit> c;

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    C1218780hiD.LIZIZ(1, this.a);
                    String strValueOf = String.valueOf(editable);
                    if (StringsKt__StringsKt.indexOf$default((CharSequence) strValueOf, '\r', 0, false, 6, (Object) null) >= 0 || StringsKt__StringsKt.indexOf$default((CharSequence) strValueOf, '\n', 0, false, 6, (Object) null) >= 0) {
                        this.a.setText(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(strValueOf, "\r", "", false, 4, (Object) null), "\n", "", false, 4, (Object) null));
                        EditText editText2 = this.a;
                        editText2.setSelection(editText2.getText().length());
                        C1218780hiD.LIZLLL(this.b);
                    }
                    Function1<Boolean, Unit> function13 = this.c;
                    if (function13 != null) {
                        function13.invoke(Boolean.FALSE);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(voteEditText4, "editText");
                    this.a = voteEditText4;
                    this.b = voteEditText;
                    this.c = function12;
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                    C1218780hiD.LIZJ(this.a, 20.0d);
                }
            });
        }
        C0T36.LJIIIIZZ().getClass();
        Typeface typefaceLJIIJJI = C0T36.LJIIJJI("方正兰亭特黑简体");
        if (typefaceLJIIJJI != null) {
            ((TextView) LIZ(R.id.hyr)).setTypeface(typefaceLJIIJJI);
        }
        C1218780hiD.LIZJ((EditText) LIZ(R.id.hyr), 10.0d);
        LIZ(R.id.hyr).setOnKeyListener(new View.OnKeyListener() { // from class: X.0hiF
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                if (66 == i2 && keyEvent.getAction() == 0 && C1218780hiD.LIZ >= 3) {
                    return true;
                }
                return false;
            }
        });
    }

    public final VoteStruct getVoteStructWithDefaultValue() throws Resources.NotFoundException {
        boolean z;
        VoteStruct voteStruct = new VoteStruct();
        voteStruct.setQuestion(((VoteEditText) LIZ(R.id.hyr)).getRealInput());
        OptionsBean optionsBean = new OptionsBean();
        String strValueOf = String.valueOf(((C842190Wu6) ((ArrayList) this.d).get(0)).LIZIZ.getText());
        if (strValueOf.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            strValueOf = getContext().getResources().getString(R.string.__res_0x7f11b801);
            Intrinsics.checkNotNullExpressionValue(strValueOf, "getString(...)");
        }
        optionsBean.setPostOption(strValueOf);
        OptionsBean optionsBean2 = new OptionsBean();
        String strValueOf2 = String.valueOf(((C842190Wu6) ((ArrayList) this.d).get(1)).LIZIZ.getText());
        if (strValueOf2.length() == 0) {
            strValueOf2 = getContext().getResources().getString(R.string.__res_0x7f11b802);
            Intrinsics.checkNotNullExpressionValue(strValueOf2, "getString(...)");
        }
        optionsBean2.setPostOption(strValueOf2);
        voteStruct.setOptions(CollectionsKt__CollectionsKt.listOf((Object[]) new OptionsBean[]{optionsBean, optionsBean2}));
        voteStruct.voteType = this.e;
        return voteStruct;
    }

    public final void setOnItemChanged(Function1<? super Boolean, Unit> function1) {
        this.b = function1;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.vot2.VotingStickerView", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_vote_VotingStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setEditEnable(boolean z) {
        ((TextView) LIZ(R.id.hyr)).setEnabled(z);
        for (C842190Wu6 c842190Wu6 : this.d) {
            c842190Wu6.LIZIZ.setEnabled(z);
            c842190Wu6.LIZ.setClickable(z);
        }
    }

    public final void setEditTextFocusable(int i) {
        VoteEditText voteEditText;
        LIZ(R.id.hyr).setVisibility(0);
        LIZ(R.id.ohq).setVisibility(0);
        if (i == 0) {
            C1218780hiD.LIZLLL((EditText) LIZ(R.id.hyr));
            return;
        }
        C842190Wu6 c842190Wu6 = (C842190Wu6) CollectionsKt___CollectionsKt.getOrNull(this.d, i - 1);
        if (c842190Wu6 == null || (voteEditText = c842190Wu6.LIZIZ) == null) {
            return;
        }
        C1218780hiD.LIZLLL(voteEditText);
    }

    public final void setTouchEnable(boolean z) {
        ((VoteEditText) LIZ(R.id.hyr)).setMode(z);
        Iterator<C842190Wu6> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ.setMode(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VotingStickerView(Context context, AttributeSet attr) throws Throwable {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.a = new LinkedHashMap();
        int iLIZ = C423810Gcq.LIZ(73.0d);
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 226, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d = new ArrayList();
        this.f = new ACListenerS40S0100000_2(this, 4599);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d44fb, this, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.c = linearLayout;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout = null;
        }
        addView(linearLayout);
        LinearLayout linearLayout3 = this.c;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout3 = null;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        String string = getContext().getString(R.string.__res_0x7f11b801);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        linearLayout3.addView(LIZIZ(context2, string).LIZ);
        LinearLayout linearLayout4 = this.c;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        } else {
            linearLayout2 = linearLayout4;
        }
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        String string2 = getContext().getString(R.string.__res_0x7f11b802);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        linearLayout2.addView(LIZIZ(context3, string2).LIZ);
        Math.max(C706770RhA.LIZJ(getContext()) / 4, iLIZ);
        LIZJ();
    }

    public final C842190Wu6 LIZIZ(Context context, CharSequence charSequence) {
        LinearLayout linearLayout = this.c;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout = null;
        }
        C842190Wu6 c842190Wu6 = new C842190Wu6(context, linearLayout, charSequence);
        ((ArrayList) this.d).add(c842190Wu6);
        C1218780hiD.LIZJ(c842190Wu6.LIZIZ, 20.0d);
        c842190Wu6.LIZIZ.setLayerType(1, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c842190Wu6.LIZJ, this.f);
        c842190Wu6.LIZIZ.setFilters(new InputFilter[0]);
        c842190Wu6.LIZJ.setTag(c842190Wu6);
        VoteEditText view = c842190Wu6.LIZIZ;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff");
        int iLIZ = C423810Gcq.LIZ(22.0d);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#3d000000");
        int iLIZ2 = C423810Gcq.LIZ(4.0d);
        Intrinsics.checkNotNullParameter(view, "view");
        C1218820hiH c1218820hiH = new C1218820hiH();
        c1218820hiH.LJI[0] = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        c1218820hiH.LIZIZ = iLIZ;
        c1218820hiH.LIZJ = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
        c1218820hiH.LIZLLL = iLIZ2;
        c1218820hiH.LJ = 0;
        c1218820hiH.LJFF = 0;
        final int i = c1218820hiH.LIZ;
        final int[] iArr = c1218820hiH.LJI;
        final int i2 = c1218820hiH.LIZIZ;
        final int i3 = c1218820hiH.LIZJ;
        final int i4 = c1218820hiH.LIZLLL;
        final int i5 = c1218820hiH.LJ;
        final int i6 = c1218820hiH.LJFF;
        Drawable drawable = new Drawable(i, iArr, i2, i3, i4, i5, i6) { // from class: X.04AK
            public static final /* synthetic */ int LJIIIZ = 0;
            public final int LIZ;
            public final int[] LIZIZ;
            public final int LIZJ;
            public final int LIZLLL;
            public final int LJ;
            public final int LJFF;
            public final Paint LJI;
            public final Paint LJII;
            public RectF LJIIIIZZ;

            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                return -3;
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i7) {
                this.LJI.setAlpha(i7);
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
                this.LJI.setColorFilter(colorFilter);
            }

            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                int[] iArr2 = this.LIZIZ;
                if (iArr2 != null) {
                    if (iArr2.length == 1) {
                        this.LJII.setColor(iArr2[0]);
                    } else {
                        Paint paint = this.LJII;
                        RectF rectF = this.LJIIIIZZ;
                        Intrinsics.checkNotNull(rectF);
                        float f = rectF.left;
                        RectF rectF2 = this.LJIIIIZZ;
                        Intrinsics.checkNotNull(rectF2);
                        float f2 = 2;
                        float fHeight = rectF2.height() / f2;
                        RectF rectF3 = this.LJIIIIZZ;
                        Intrinsics.checkNotNull(rectF3);
                        float f3 = rectF3.right;
                        RectF rectF4 = this.LJIIIIZZ;
                        Intrinsics.checkNotNull(rectF4);
                        paint.setShader(new LinearGradient(f, fHeight, f3, rectF4.height() / f2, this.LIZIZ, (float[]) null, Shader.TileMode.CLAMP));
                    }
                }
                if (this.LIZ == 1) {
                    RectF rectF5 = this.LJIIIIZZ;
                    Intrinsics.checkNotNull(rectF5);
                    int i7 = this.LIZJ;
                    canvas.drawRoundRect(rectF5, i7, i7, this.LJI);
                    RectF rectF6 = this.LJIIIIZZ;
                    Intrinsics.checkNotNull(rectF6);
                    int i8 = this.LIZJ;
                    canvas.drawRoundRect(rectF6, i8, i8, this.LJII);
                    return;
                }
                RectF rectF7 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(rectF7);
                float fCenterX = rectF7.centerX();
                RectF rectF8 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(rectF8);
                float fCenterY = rectF8.centerY();
                RectF rectF9 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(rectF9);
                float fWidth = rectF9.width();
                RectF rectF10 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(rectF10);
                float f4 = 2;
                canvas.drawCircle(fCenterX, fCenterY, Math.min(fWidth, rectF10.height()) / f4, this.LJI);
                RectF rectF11 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(rectF11);
                float fCenterX2 = rectF11.centerX();
                RectF rectF12 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(rectF12);
                float fCenterY2 = rectF12.centerY();
                RectF rectF13 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(rectF13);
                float fWidth2 = rectF13.width();
                RectF rectF14 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(rectF14);
                canvas.drawCircle(fCenterX2, fCenterY2, Math.min(fWidth2, rectF14.height()) / f4, this.LJII);
            }

            @Override // android.graphics.drawable.Drawable
            public final void setBounds(int i7, int i8, int i9, int i10) {
                super.setBounds(i7, i8, i9, i10);
                int i11 = this.LIZLLL;
                int i12 = this.LJ;
                int i13 = this.LJFF;
                this.LJIIIIZZ = new RectF((i7 + i11) - i12, (i8 + i11) - i13, (i9 - i11) - i12, (i10 - i11) - i13);
            }

            {
                this.LIZ = i;
                this.LIZIZ = iArr;
                this.LIZJ = i2;
                this.LIZLLL = i4;
                this.LJ = i5;
                this.LJFF = i6;
                Paint paint = new Paint();
                this.LJI = paint;
                paint.setColor(0);
                paint.setAntiAlias(true);
                paint.setShadowLayer(i4, i5, i6, i3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
                Paint paint2 = new Paint();
                this.LJII = paint2;
                paint2.setAntiAlias(true);
            }
        };
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, drawable);
        return c842190Wu6;
    }
}
