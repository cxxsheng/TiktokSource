package com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit;

import X.C05U6;
import X.C0XNL;
import X.C1373670lk2;
import X.C1883050yzc;
import X.C1897580zN3;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897500zMv;
import X.InterfaceC1897540zMz;
import X.InterfaceC548100LUv;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.ChapterInputView;
import com.ss.ugc.aweme.creative.ChapterDetail;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes32.dex */
public final class ChapterInputView extends FrameLayout implements InterfaceC1897540zMz {
    public final EditText a;
    public final AppCompatTextView b;
    public InterfaceC1897460zMr c;
    public InterfaceC1897500zMv d;
    public ChapterMob e;
    public ChapterDetail f;
    public final C1883050yzc g;
    public C1897580zN3 h;
    public InterfaceC548100LUv i;
    public final float j;
    public boolean k;

    public final boolean LIZ(int i) {
        if (128 > i) {
            return false;
        }
        if (i >= 688) {
            if (768 > i) {
                return false;
            }
            if (i >= 1024) {
                if (1536 > i) {
                    return false;
                }
                if (i >= 1792) {
                    if (3072 > i) {
                        return false;
                    }
                    if (i >= 3200) {
                        if (7616 > i) {
                            return false;
                        }
                        if (i >= 7680 && i >= 7936) {
                            if (8192 > i) {
                                return false;
                            }
                            if (i >= 8352) {
                                if (8400 > i) {
                                    return false;
                                }
                                if (i >= 8528) {
                                    if (8592 > i) {
                                        return false;
                                    }
                                    if (i >= 9216) {
                                        if (9312 > i) {
                                            return false;
                                        }
                                        if (i >= 9728 && i >= 10224) {
                                            if (10496 > i) {
                                                return false;
                                            }
                                            if (i >= 10752) {
                                                if (11008 > i) {
                                                    return false;
                                                }
                                                if (i >= 11264) {
                                                    if (11360 > i) {
                                                        return false;
                                                    }
                                                    if (i >= 11392) {
                                                        if (11776 > i) {
                                                            return false;
                                                        }
                                                        if (i >= 11904) {
                                                            if (42128 > i) {
                                                                return false;
                                                            }
                                                            if (i >= 42192) {
                                                                if (57344 > i) {
                                                                    return false;
                                                                }
                                                                if (i >= 63744) {
                                                                    if (65024 > i) {
                                                                        return false;
                                                                    }
                                                                    if (i >= 65040) {
                                                                        if (65072 > i) {
                                                                            return false;
                                                                        }
                                                                        if (i >= 65104) {
                                                                            if (126976 > i) {
                                                                                return false;
                                                                            }
                                                                            if (i >= 127024) {
                                                                                if (127136 > i) {
                                                                                    return false;
                                                                                }
                                                                                if (i >= 127232 && i >= 128592) {
                                                                                    if (128640 > i) {
                                                                                        return false;
                                                                                    }
                                                                                    if (i >= 128768) {
                                                                                        if (129296 > i) {
                                                                                            return false;
                                                                                        }
                                                                                        if (i >= 129388 && (129408 > i || i >= 129505)) {
                                                                                            return false;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // X.InterfaceC1897540zMz
    public final void m8() {
        this.a.requestFocus();
        KeyboardUtils.LIZIZ(this.a);
        this.f = null;
    }

    public final void LIZIZ(boolean z) {
        if (this.k != z) {
            this.k = z;
            if (!z) {
                C1883050yzc c1883050yzc = this.g;
                c1883050yzc.a = 0;
                c1883050yzc.LIZ();
            }
        }
    }

    @Override // X.InterfaceC1897540zMz
    public final void l8(ChapterDetail chapter) {
        int length;
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        this.a.requestFocus();
        KeyboardUtils.LIZIZ(this.a);
        this.a.setText(chapter.getDesc());
        String desc = chapter.getDesc();
        if (desc != null) {
            length = desc.length();
        } else {
            length = 0;
        }
        int length2 = this.a.length();
        if (length > length2) {
            length = length2;
        }
        this.a.setSelection(length);
        this.f = chapter;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.edi.ChapterInputView", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_edit_ChapterInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C1883050yzc c1883050yzc = new C1883050yzc(this);
        this.g = c1883050yzc;
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.j = fRoundToInt;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d018b, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d5y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hep);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.a = editText;
        editText.clearFocus();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.heq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.b = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        setTranslationY(fRoundToInt);
        setVisibility(0);
        C1373670lk2.LIZLLL(this, AFLambdaS335S0000000_37.get$arr$(657));
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: X.0zM5
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(insets, "insets");
                Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.ime());
                Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("apply window insets ");
                sb.append(insets2);
                C1115310f1K.LIZ("ChapterInputView", StringBuilderCache.release(sb));
                int i = insets2.bottom;
                if (i == 0) {
                    this.a.a.clearFocus();
                    ChapterInputView chapterInputView = this.a;
                    chapterInputView.setTranslationY(chapterInputView.j);
                    this.a.LIZIZ(false);
                } else {
                    this.a.setTranslationY(-i);
                    this.a.LIZIZ(true);
                }
                return insets.consumeSystemWindowInsets();
            }
        });
        C1373670lk2.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 300, new ALambdaS868S0100000_37(this, 378));
        C1373670lk2.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 300, new ALambdaS868S0100000_37(this, 379));
        C05U6.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        C05U6.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        editText.setFilters(new C1883050yzc[]{c1883050yzc});
        c1883050yzc.a = 0;
        c1883050yzc.LIZ();
    }
}
