package com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply;

import X.C1743950vNG;
import X.C1848030y58;
import X.C1848160y5L;
import X.C555440Ljf;
import X.InterfaceC1848130y5I;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.InputEditPanel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class BasicFastReplyAdapter implements InterfaceC1848130y5I {
    public final C1848030y58 LIZ;
    public View LIZIZ;
    public RemoteImageView LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public TextView LJFF;
    public EditText LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC1848130y5I
    public void LIZIZ() {
    }

    @Override // X.InterfaceC1848130y5I
    public void LIZJ(String str) {
    }

    @Override // X.InterfaceC1848130y5I
    public boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC1848130y5I
    public void LJFF(InputEditPanel inputEditPanel) {
    }

    @Override // X.InterfaceC1848130y5I
    public void LJIIIIZZ(Function0<Unit> function0) {
    }

    @Override // X.InterfaceC1848130y5I
    public void LJIIJJI(FragmentActivity fragmentActivity) {
    }

    @Override // X.InterfaceC1848130y5I
    public boolean LJIIL() {
        return false;
    }

    @Override // X.InterfaceC1848130y5I
    public IMContact LJIILIIL() {
        return null;
    }

    @Override // X.InterfaceC1848130y5I
    public boolean LJIILL() {
        return false;
    }

    @Override // X.InterfaceC1848130y5I
    public void LJIILLIIL() {
    }

    @Override // X.InterfaceC1848130y5I
    public void LJIIZILJ() {
    }

    @Override // X.InterfaceC1848130y5I
    public void LJIJ(FragmentActivity fragmentActivity) {
    }

    @Override // X.InterfaceC1848130y5I
    public void LJIJJ() {
    }

    @Override // X.InterfaceC1848130y5I
    public boolean canReply() {
        return true;
    }

    @Override // X.InterfaceC1848130y5I
    public Bundle getBundle() {
        return null;
    }

    @Override // X.InterfaceC1848130y5I
    public String getEnterFrom() {
        return null;
    }

    @Override // X.InterfaceC1848130y5I
    public int getLayoutId() {
        return R.layout.__res_0x7f0d1687;
    }

    @Override // X.InterfaceC1848130y5I
    public void onCreate() {
    }

    @Override // X.InterfaceC1848130y5I
    public void onPause() {
    }

    @Override // X.InterfaceC1848130y5I
    public final void onResume() {
    }

    @Override // X.InterfaceC1848130y5I
    public void LJIILJJIL(C1848160y5L fastData) {
        Intrinsics.checkNotNullParameter(fastData, "fastData");
    }

    public BasicFastReplyAdapter(C1848030y58 replyParams) {
        Intrinsics.checkNotNullParameter(replyParams, "replyParams");
        this.LIZ = replyParams;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 658));
    }

    public void LJIJJLI(View view) {
        int i;
        int i2;
        int i3;
        RoundingParams roundingParams;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        EditText editText;
        int length;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZIZ = view;
        this.LIZJ = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bh__res_0x7f0a0e2a);
        EditText editText2 = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.isy);
        if (editText2 != null) {
            C1743950vNG.LIZ(editText2);
        } else {
            editText2 = null;
        }
        this.LJI = editText2;
        this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bh9);
        this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bh__res_0x7f0a0e28);
        this.LJFF = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bh_);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0xt_res_0x7f0aaf37);
        int i6 = 8;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (this.LIZ.LIZIZ.getCanShowDescriptionView()) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i5);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lxv);
        if (imageView != null) {
            if (this.LIZ.LIZIZ.getCanShowSmallEmojiBtn()) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            imageView.setVisibility(i4);
        }
        EditText editText3 = this.LJI;
        if (editText3 != null) {
            editText3.setHint(this.LIZ.LIZIZ.getEditHintStr());
        }
        if (!TextUtils.isEmpty(this.LIZ.LIZIZ.getEditTextStr()) && (editText = this.LJI) != null) {
            editText.setText(this.LIZ.LIZIZ.getEditTextStr());
            String editTextStr = this.LIZ.LIZIZ.getEditTextStr();
            if (editTextStr != null) {
                length = editTextStr.length();
            } else {
                length = 0;
            }
            editText.setSelection(length);
        }
        RemoteImageView remoteImageView = this.LIZJ;
        if (remoteImageView != null) {
            if (this.LIZ.LIZIZ.getCoverUrlModel() == null) {
                TextView textView = this.LJ;
                if (textView != null) {
                    IMViewExtKt.LIZJ(textView, 0);
                }
                i3 = 8;
            } else {
                C555440Ljf c555440Ljf = new C555440Ljf(this.LIZJ);
                c555440Ljf.LIZ("cause_BasicFastReplyAdapter");
                c555440Ljf.LIZ.setUrlModel(this.LIZ.LIZIZ.getCoverUrlModel());
                boolean zIsCoverAvatar = this.LIZ.LIZIZ.isCoverAvatar();
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LJJI = zIsCoverAvatar;
                ImFrescoHelper.loadFresco(frescoLoadParams);
                if (this.LIZ.LIZIZ.isCoverAvatar()) {
                    RemoteImageView remoteImageView2 = this.LIZJ;
                    if (remoteImageView2 == null || (hierarchy2 = remoteImageView2.getHierarchy()) == null || (roundingParams = hierarchy2.getRoundingParams()) == null) {
                        roundingParams = new RoundingParams();
                    }
                    roundingParams.setRoundAsCircle(true);
                    RemoteImageView remoteImageView3 = this.LIZJ;
                    if (remoteImageView3 != null && (hierarchy = remoteImageView3.getHierarchy()) != null) {
                        hierarchy.setRoundingParams(roundingParams);
                    }
                    RemoteImageView remoteImageView4 = this.LIZJ;
                    if (remoteImageView4 != null) {
                        remoteImageView4.setBackground(null);
                    }
                }
                i3 = 0;
            }
            remoteImageView.setVisibility(i3);
        }
        TextView textView2 = this.LJ;
        if (textView2 != null) {
            String authorLeftStr = this.LIZ.LIZIZ.getAuthorLeftStr();
            if (authorLeftStr != null) {
                TextView textView3 = this.LJ;
                if (textView3 != null) {
                    textView3.setText(authorLeftStr);
                }
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView2.setVisibility(i2);
        }
        TextView textView4 = this.LIZLLL;
        if (textView4 != null) {
            String showName = this.LIZ.LIZIZ.getShowName();
            if (showName != null) {
                TextView textView5 = this.LIZLLL;
                if (textView5 != null) {
                    textView5.setText(showName);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView4.setVisibility(i);
        }
        TextView textView6 = this.LJFF;
        if (textView6 != null) {
            String authorRightStr = this.LIZ.LIZIZ.getAuthorRightStr();
            if (authorRightStr != null) {
                TextView textView7 = this.LJFF;
                if (textView7 != null) {
                    textView7.setText(authorRightStr);
                }
                i6 = 0;
            }
            textView6.setVisibility(i6);
        }
    }

    @Override // X.InterfaceC1848130y5I
    public void LIZLLL(InputEditPanel inputEditPanel, Function0<Unit> function0) {
        if (inputEditPanel != null) {
            KeyboardUtils.dismissKeyboard(inputEditPanel.getIInputPanelView().LIZLLL());
        }
        function0.invoke();
    }
}
