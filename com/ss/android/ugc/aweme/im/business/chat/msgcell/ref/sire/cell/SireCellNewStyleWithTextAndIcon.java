package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell;

import X.AbstractC576280McB;
import X.C0MNF;
import X.C1702080uHj;
import X.C1865690yXc;
import X.C555440Ljf;
import X.C574910MZy;
import X.C576450McS;
import X.C576830Md4;
import X.InterfaceC576170Mc0;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class SireCellNewStyleWithTextAndIcon extends AbstractC576280McB {
    public TextView i;
    public RemoteImageView j;
    public ImImageView k;
    public FrameLayout l;

    @Override // X.AbstractC576280McB
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.AbstractC576280McB
    public final boolean LIZLLL() {
        return false;
    }

    public boolean LJIL() {
        return !(this instanceof C0MNF);
    }

    public int LJJII(RefMsgHint refHint) {
        Intrinsics.checkNotNullParameter(refHint, "refHint");
        return -1;
    }

    public UrlModel LJJIII(RefMsgHint refHint) {
        Intrinsics.checkNotNullParameter(refHint, "refHint");
        return null;
    }

    public String LJJIIJ(RefMsgHint refHint) {
        Intrinsics.checkNotNullParameter(refHint, "refHint");
        return null;
    }

    public static int LJJI() {
        AhaUtil.Companion.getClass();
        return C1865690yXc.LIZ(40.0f);
    }

    public static int LJJIFFI() {
        AhaUtil.Companion.getClass();
        return C1865690yXc.LIZ(40.0f);
    }

    public static float LJJ() {
        if (ABIMExperienceOptPart1.LJFF()) {
            return ABIMExperienceOptPart1.LJIILIIL();
        }
        AhaUtil.Companion.getClass();
        return C1865690yXc.LIZ(8.0f);
    }

    @Override // X.AbstractC576280McB
    public void LJFF() throws Throwable {
        TextView textView;
        RemoteImageView remoteImageView;
        ImImageView imImageView;
        super.LJFF();
        View view = this.d;
        FrameLayout frameLayout = null;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5g1_res_0x7f0ad07d);
        } else {
            textView = null;
        }
        this.i = textView;
        View view2 = this.d;
        if (view2 != null) {
            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.b3);
        } else {
            remoteImageView = null;
        }
        this.j = remoteImageView;
        View view3 = this.d;
        if (view3 != null) {
            imImageView = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.nbj);
        } else {
            imImageView = null;
        }
        this.k = imImageView;
        View view4 = this.d;
        if (view4 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.ixx);
        }
        this.l = frameLayout;
    }

    public final void LJIJJLI(Message message) {
        InterfaceC576170Mc0 interfaceC576170Mc0;
        RefMsgHint refMsgHint = this.g;
        if (refMsgHint == null || (interfaceC576170Mc0 = this.e) == null) {
            return;
        }
        String strLIZIZ = SireUtils$Text.LIZ.LIZIZ(message, refMsgHint, interfaceC576170Mc0, new ALambdaS236S0300000_13(interfaceC576170Mc0, this, message, 16));
        StringBuilder sb = new StringBuilder();
        if (!(this instanceof C0MNF)) {
            sb.append(strLIZIZ);
            sb.append("：");
        }
        sb.append(LJJIIJZLJL(message, refMsgHint));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        TextView textView = this.i;
        if (textView != null) {
            textView.setText(string);
        }
        if (string.length() <= Constants.LIZLLL && (!(this instanceof C576450McS))) {
            EmojiViewHelper.LJII(this.i, " TextSireViewManager.updateHintRef", "chat_room_msg");
        }
        FrameLayout frameLayout = this.l;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            TextView textView2 = this.i;
            if (textView2 != null) {
                AhaUtil.Companion.getClass();
                IMViewExtKt.LIZLLL(textView2, 0, 0, C1865690yXc.LIZ(8.0f), 0);
                return;
            }
            return;
        }
        TextView textView3 = this.i;
        if (textView3 == null) {
            return;
        }
        IMViewExtKt.LIZLLL(textView3, 0, 0, 0, 0);
    }

    public String LJJIIJZLJL(Message currentMessage, RefMsgHint refHint) {
        Intrinsics.checkNotNullParameter(refHint, "refHint");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        BaseContent refMsgContent = refHint.getRefMsgContent();
        if (!(refMsgContent instanceof BaseContent)) {
            refMsgContent = null;
        }
        int refMsgType = refHint.getRefMsgType();
        String content = refHint.getContent();
        String str = "";
        if (content == null) {
            content = "";
        }
        String refMsgUid = refHint.getRefMsgUid();
        if (refMsgUid != null) {
            str = refMsgUid;
        }
        return C576830Md4.LIZLLL(refMsgContent, currentMessage, refMsgType, content, str, this.f);
    }

    @Override // X.AbstractC576280McB
    public void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        Message currentMsg;
        SessionInfo sessionInfo;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        this.g = refMsgHint;
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null && (currentMsg = interfaceC576170Mc0.getCurrentMsg()) != null) {
            if (LJIL()) {
                LJIJJ(currentMsg, refMsgHint);
            } else {
                FrameLayout frameLayout = this.l;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
            }
            TextView textView = this.i;
            if (textView != null) {
                textView.setMaxLines(2);
            }
            TextView textView2 = this.i;
            if (textView2 != null) {
                InterfaceC576170Mc0 interfaceC576170Mc02 = this.e;
                if (interfaceC576170Mc02 != null) {
                    sessionInfo = interfaceC576170Mc02.getSessionInfo();
                } else {
                    sessionInfo = null;
                }
                int iLJ = C576830Md4.LJ(this.f, sessionInfo);
                FrameLayout frameLayout2 = this.l;
                if (frameLayout2 != null && frameLayout2.getVisibility() == 0) {
                    iLJ -= LJJIFFI();
                }
                textView2.setMaxWidth(iLJ);
            }
            LJIJJLI(currentMsg);
            InterfaceC576170Mc0 interfaceC576170Mc03 = this.e;
            if (interfaceC576170Mc03 != null) {
                View view = this.d;
                if (view != null) {
                    view.setBackground(C576830Md4.LIZJ(interfaceC576170Mc03, this.f));
                }
                if (interfaceC576170Mc03.isWallpaperFinalSet()) {
                    TextView textView3 = this.i;
                    if (textView3 != null) {
                        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, R.color.white));
                        return;
                    }
                    return;
                }
                TextView textView4 = this.i;
                if (textView4 == null) {
                    return;
                }
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, R.color.__res_0x7f060198));
            }
        }
    }

    public void LJIJJ(Message currentMessage, RefMsgHint refHint) {
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        GenericDraweeHierarchy hierarchy3;
        Intrinsics.checkNotNullParameter(refHint, "refHint");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        UrlModel urlModelLJJIII = LJJIII(refHint);
        String strLJJIIJ = LJJIIJ(refHint);
        int iLJJII = LJJII(refHint);
        if (urlModelLJJIII != null && C574910MZy.LIZIZ(urlModelLJJIII)) {
            float fLJJ = LJJ();
            RemoteImageView remoteImageView = this.j;
            if (remoteImageView != null && (hierarchy3 = remoteImageView.getHierarchy()) != null) {
                hierarchy3.setRoundingParams(RoundingParams.fromCornersRadius(fLJJ));
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.j);
            c555440Ljf.LIZ.setUrlModel(urlModelLJJIII);
            c555440Ljf.LIZ.LJFF = LJJIFFI();
            c555440Ljf.LIZ.LJI = LJJI();
            c555440Ljf.LIZ("SireCellNewStyleWithTextAndIcon");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            return;
        }
        if (strLJJIIJ != null) {
            float fLJJ2 = LJJ();
            RemoteImageView remoteImageView2 = this.j;
            if (remoteImageView2 != null && (hierarchy2 = remoteImageView2.getHierarchy()) != null) {
                hierarchy2.setRoundingParams(RoundingParams.fromCornersRadius(fLJJ2));
            }
            C555440Ljf c555440Ljf2 = new C555440Ljf(this.j);
            c555440Ljf2.LIZ.LIZLLL = strLJJIIJ;
            c555440Ljf2.LIZ.LJFF = LJJIFFI();
            c555440Ljf2.LIZ.LJI = LJJI();
            c555440Ljf2.LIZ("SireCellNewStyleWithTextAndIcon");
            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
            return;
        }
        if (iLJJII != -1) {
            float fLJJ3 = LJJ();
            RemoteImageView remoteImageView3 = this.j;
            if (remoteImageView3 != null && (hierarchy = remoteImageView3.getHierarchy()) != null) {
                hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(fLJJ3));
            }
            C555440Ljf c555440Ljf3 = new C555440Ljf(this.j);
            c555440Ljf3.LIZ.LJ = iLJJII;
            c555440Ljf3.LIZ.LJFF = LJJIFFI();
            c555440Ljf3.LIZ.LJI = LJJI();
            c555440Ljf3.LIZ("SireCellNewStyleWithTextAndIcon");
            ImFrescoHelper.loadFresco(c555440Ljf3.LIZ);
            return;
        }
        FrameLayout frameLayout = this.l;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SireCellNewStyleWithTextAndIcon(ViewGroup parentView, int i, int i2) {
        super(parentView, i, i2);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }
}
