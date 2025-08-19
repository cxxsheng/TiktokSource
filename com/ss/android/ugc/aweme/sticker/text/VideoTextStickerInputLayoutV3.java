package com.ss.android.ugc.aweme.sticker.text;

import X.C0XNL;
import X.C1360650lP2;
import X.C1361390lQE;
import X.C1370970lfg;
import X.C1370980lfh;
import X.C744830T3m;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.experiment.EditPageEnableNewTextTemplate;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class VideoTextStickerInputLayoutV3 extends TextStickerInputLayoutV3 {
    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3
    public final C1360650lP2 LJIILJJIL(boolean z) {
        if (!EditPageEnableNewTextTemplate.LIZ() && !z) {
            return new C1360650lP2(this);
        }
        return new TextStickerInputLayoutV3.AlignGroup();
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3
    public final C1361390lQE LJIILL(boolean z) {
        if (!EditPageEnableNewTextTemplate.LIZ() && !z) {
            return new C1361390lQE(this);
        }
        return new C1361390lQE() { // from class: X.0lQD
            @Override // X.C1361390lQE
            public final void LIZIZ() {
                TextStickerEditText mEditText;
                ColorSelectLayout colorSelectLayout = this.LIZIZ;
                if (colorSelectLayout != null) {
                    colorSelectLayout.setSelectColorView(this.LIZ);
                }
                if (this.LJ.getCurEffect() == null && (mEditText = this.LJ.getMEditText()) != null) {
                    mEditText.LIZJ(this.LIZ, this.LJ.getMShade().LIZ);
                }
            }

            {
                super(this.LJ);
            }

            @Override // X.C1361390lQE
            public final void LIZ(View view) {
                if (view == null) {
                    return;
                }
                ColorSelectLayout colorSelectLayout = (ColorSelectLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d7__res_0x7f0a1f80);
                this.LIZIZ = colorSelectLayout;
                if (colorSelectLayout != null) {
                    colorSelectLayout.setNewStyle(this.LJ.f9673J);
                }
                ColorSelectLayout colorSelectLayout2 = this.LIZIZ;
                if (colorSelectLayout2 != null) {
                    final TextStickerInputLayoutV3 textStickerInputLayoutV3 = this.LJ;
                    colorSelectLayout2.setColorChangeListener(new InterfaceC1372180lhd() { // from class: X.0lQC
                        @Override // X.InterfaceC1372180lhd
                        public final void LIZ(int i) {
                            AbstractC737950SqM abstractC737950SqM;
                            int i2;
                            if (textStickerInputLayoutV3.getCurEffect() == null) {
                                TextStickerEditText mEditText = textStickerInputLayoutV3.getMEditText();
                                if (mEditText != null) {
                                    mEditText.LIZJ(i, textStickerInputLayoutV3.getMShade().LIZ);
                                }
                            } else {
                                TextStickerInputLayoutV3.Template template = textStickerInputLayoutV3.getTemplate();
                                if (template != null && (abstractC737950SqM = template.LIZ) != null) {
                                    TextStickerInputLayoutV3.Template template2 = textStickerInputLayoutV3.getTemplate();
                                    if (template2 != null) {
                                        i2 = template2.LJFF;
                                    } else {
                                        i2 = 0;
                                    }
                                    abstractC737950SqM.LJIIL(i2, null, Integer.valueOf(i), null, null);
                                }
                            }
                            this.LIZ = i;
                            InterfaceC709600Rlj mTextStickerInputMobListener = textStickerInputLayoutV3.getMTextStickerInputMobListener();
                            if (mTextStickerInputMobListener != null) {
                                mTextStickerInputMobListener.LJIILLIIL(i);
                            }
                            this.LIZJ = true;
                        }
                    });
                }
                LIZIZ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3, com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3
    public final BaseTextStickerInputLayoutV3.Font LJIILLIIL(boolean z) {
        if (!EditPageEnableNewTextTemplate.LIZ() && !z) {
            return new C1370970lfg(this);
        }
        return new C1370980lfh(this);
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3
    public final C744830T3m LJIIZILJ(boolean z) {
        if (!EditPageEnableNewTextTemplate.LIZ() && !z) {
            return new C744830T3m(this);
        }
        return new TextStickerInputLayoutV3.ShadeGroup();
    }

    @Override // com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3, com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3
    public final int LJIJI(boolean z) {
        if (!EditPageEnableNewTextTemplate.LIZ() && !z) {
            return R.layout.__res_0x7f0d031c;
        }
        setNewStyle(true);
        return R.layout.__res_0x7f0d031a;
    }

    @Override // com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3, com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3, com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.VideoTextStickerInputLayoutV3", "com_ss_android_ugc_aweme_sticker_text_VideoTextStickerInputLayoutV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTextStickerInputLayoutV3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
