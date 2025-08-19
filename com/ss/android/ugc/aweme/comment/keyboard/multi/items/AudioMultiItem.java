package com.ss.android.ugc.aweme.comment.keyboard.multi.items;

import X.InterfaceC1049520dJD;
import X.InterfaceC1049590dJK;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerExtKt;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.MulItemData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;

/* loaded from: classes18.dex */
public final class AudioMultiItem implements InterfaceC1049590dJK {
    public final InterfaceC1049520dJD LIZ;

    @Override // X.InterfaceC1049590dJK
    public final void LIZ() {
    }

    @Override // X.InterfaceC1049590dJK
    public final String LIZJ() {
        return "audio";
    }

    @Override // X.InterfaceC1049590dJK
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1049590dJK
    public final boolean canShow() {
        return false;
    }

    @Override // X.InterfaceC1049590dJK
    public final void onShow() {
    }

    @Override // X.InterfaceC1049590dJK
    public final String tag() {
        return "audio";
    }

    @Override // X.InterfaceC1049590dJK
    public final MulItemData LIZIZ() {
        MulItemData mulItemData = new MulItemData();
        mulItemData.LJIILL(R.drawable.ic_s_s_mic_filled_20);
        mulItemData.LJIILJJIL(Integer.valueOf(R.color.TextReverse2));
        mulItemData.LJIILLIIL(R.string.__res_0x7f1109ca);
        mulItemData.LJIIIZ(R.string.__res_0x7f110932);
        mulItemData.LJIIL();
        mulItemData.LJIIJ(R.string.__res_0x7f1109cb);
        return mulItemData;
    }

    @Override // X.InterfaceC1049590dJK
    public final void onItemClick() {
        InputContent inputContentNa;
        ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 304);
        InterfaceC1049520dJD interfaceC1049520dJD = this.LIZ;
        if (interfaceC1049520dJD != null && (inputContentNa = interfaceC1049520dJD.Na()) != null && inputContentNa.LIZIZ()) {
            CommentInputManagerExtKt.LJI(null, false, false, "click_album", this.LIZ, new ALambdaS549S0200000_24(this, (AudioMultiItem) aLambdaS855S0100000_24, (Function0<Unit>) 27));
        } else {
            aLambdaS855S0100000_24.invoke();
        }
    }

    public AudioMultiItem(InterfaceC1049520dJD interfaceC1049520dJD) {
        this.LIZ = interfaceC1049520dJD;
    }
}
