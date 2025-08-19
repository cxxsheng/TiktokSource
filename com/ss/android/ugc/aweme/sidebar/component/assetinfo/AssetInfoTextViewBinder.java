package com.ss.android.ugc.aweme.sidebar.component.assetinfo;

import X.C0WY0;
import X.C0WY6;
import X.C0XF0;
import X.C604202Hd;
import X.InterfaceC828850WWq;
import X.InterfaceC829820Wa9;
import Y.ACListenerS33S0200000_20;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.sidebar.component.assetinfo.AssetInfoTextViewBinder;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarWalletStyle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AssetInfoTextViewBinder extends C0XF0<C0WY6, ViewHolder> {
    public final InterfaceC828850WWq b;

    public AssetInfoTextViewBinder(InterfaceC828850WWq methodBridge) {
        Intrinsics.checkNotNullParameter(methodBridge, "methodBridge");
        this.b = methodBridge;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (HomeSideBarWalletStyle.LIZ() == 1) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d159d, parent, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d159c, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final DuxTextView a;
        public final DuxTextView b;
        public final DuxTextView c;
        public C0WY6 d;
        public final Lazy e;
        public final /* synthetic */ AssetInfoTextViewBinder f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(AssetInfoTextViewBinder assetInfoTextViewBinder, View itemView) {
            Typeface DEFAULT;
            C0WY0 c0wy0LJIL;
            C0WY0 c0wy0LJIL2;
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.f = assetInfoTextViewBinder;
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dm);
            this.a = duxTextView;
            DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f0t);
            this.b = duxTextView2;
            DuxTextView duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uvg);
            this.c = duxTextView3;
            Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS835S0100000_4(this, 652));
            this.e = lazy;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS33S0200000_20(this, assetInfoTextViewBinder, 84));
            Context context = itemView.getContext();
            assetInfoTextViewBinder.getClass();
            if (context == null) {
                DEFAULT = Typeface.DEFAULT;
                Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            } else {
                DEFAULT = DuxFontHelper.INSTANCE.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
                if (DEFAULT == null) {
                    DEFAULT = Typeface.DEFAULT;
                    Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
                }
            }
            duxTextView2.setTypeface(DEFAULT);
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            InterfaceC829820Wa9 homeSideBarAbility = ezHomePage.getHomeSideBarAbility();
            if (homeSideBarAbility != null) {
                homeSideBarAbility.LJJJLZIJ(assetInfoTextViewBinder.b.LIZ().LIZJ, "adjust_text_size", assetInfoTextViewBinder.b.getLifeCycleOwner(), (Observer) lazy.getValue());
            }
            InterfaceC829820Wa9 homeSideBarAbility2 = ezHomePage.getHomeSideBarAbility();
            if (homeSideBarAbility2 != null && (c0wy0LJIL2 = homeSideBarAbility2.LJIL()) != null) {
                c0wy0LJIL2.LIZJ(duxTextView);
                c0wy0LJIL2.LIZJ(duxTextView3);
                c0wy0LJIL2.LIZJ(duxTextView2);
            }
            InterfaceC829820Wa9 homeSideBarAbility3 = ezHomePage.getHomeSideBarAbility();
            if (homeSideBarAbility3 != null && (c0wy0LJIL = homeSideBarAbility3.LJIL()) != null) {
                float fLIZ = c0wy0LJIL.LIZ();
                if (fLIZ > 1.0f) {
                    ViewGroup.LayoutParams layoutParams = duxTextView2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = C604202Hd.LIZ(fLIZ, layoutParams.height);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, layoutParams);
                }
            }
        }
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C0WY6 c0wy6) {
        float fLIZ;
        C0WY0 c0wy0LJIL;
        ViewHolder p0 = (ViewHolder) viewHolder;
        C0WY6 p1 = c0wy6;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        p0.getClass();
        p0.d = p1;
        DuxTextView duxTextView = p0.b;
        if (duxTextView != null) {
            duxTextView.setText(p1.LIZJ());
        }
        DuxTextView duxTextView2 = p0.a;
        if (duxTextView2 != null) {
            duxTextView2.setText(p1.LJFF());
        }
        DuxTextView duxTextView3 = p0.c;
        if (duxTextView3 != null) {
            duxTextView3.setText(p1.LJII());
        }
        if (!TextUtils.isEmpty(p1.LJII()) && HomeSideBarWalletStyle.LIZ() != 2) {
            DuxTextView duxTextView4 = p0.c;
            if (duxTextView4 != null) {
                duxTextView4.setVisibility(0);
            }
            ViewGroup.LayoutParams layoutParams = p0.itemView.getLayoutParams();
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(p0.itemView, layoutParams);
        } else {
            DuxTextView duxTextView5 = p0.c;
            if (duxTextView5 != null) {
                duxTextView5.setVisibility(8);
            }
            ViewGroup.LayoutParams layoutParams2 = p0.itemView.getLayoutParams();
            InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
            if (homeSideBarAbility != null && (c0wy0LJIL = homeSideBarAbility.LJIL()) != null) {
                fLIZ = c0wy0LJIL.LIZ();
            } else {
                fLIZ = 0.0f;
            }
            layoutParams2.height = DuxUnitExtensionKt.dp2px(C604202Hd.LIZ(fLIZ, 50));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(p0.itemView, layoutParams2);
        }
        if (!Intrinsics.areEqual(p1.LIZJ(), "****")) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0WY1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float fLIZ2;
                    AssetInfoTextViewBinder.ViewHolder viewHolder2;
                    String strLIZJ;
                    float textSize;
                    float fLIZ3;
                    C0WY0 c0wy0LJIL2;
                    C0WY0 c0wy0LJIL3;
                    InterfaceC829820Wa9 homeSideBarAbility2 = EzHomePage.INSTANCE.getHomeSideBarAbility();
                    if (homeSideBarAbility2 != null && (c0wy0LJIL3 = homeSideBarAbility2.LJIL()) != null) {
                        fLIZ2 = c0wy0LJIL3.LIZ();
                    } else {
                        fLIZ2 = 0.0f;
                    }
                    float fDp2px = DuxUnitExtensionKt.dp2px(C604202Hd.LIZ(fLIZ2, 20));
                    int itemCount = this.a.a.getItemCount();
                    for (int i = 0; i < itemCount; i++) {
                        RecyclerView.ViewHolder viewHolderLJIIJ = this.a.b.LJIIJ(i);
                        if ((viewHolderLJIIJ instanceof AssetInfoTextViewBinder.ViewHolder) && (viewHolder2 = (AssetInfoTextViewBinder.ViewHolder) viewHolderLJIIJ) != null) {
                            AssetInfoTextViewBinder assetInfoTextViewBinder = viewHolder2.f;
                            DuxTextView detailInfo = viewHolder2.b;
                            Intrinsics.checkNotNullExpressionValue(detailInfo, "detailInfo");
                            int width = viewHolder2.b.getWidth();
                            C0WY6 c0wy62 = viewHolder2.d;
                            if (c0wy62 == null || (strLIZJ = c0wy62.LIZJ()) == null) {
                                strLIZJ = "";
                            }
                            assetInfoTextViewBinder.getClass();
                            int paddingLeft = (width - detailInfo.getPaddingLeft()) - detailInfo.getPaddingRight();
                            if (paddingLeft > 0 && width > 0) {
                                InterfaceC829820Wa9 homeSideBarAbility3 = EzHomePage.INSTANCE.getHomeSideBarAbility();
                                if (homeSideBarAbility3 != null && (c0wy0LJIL2 = homeSideBarAbility3.LJIL()) != null) {
                                    fLIZ3 = c0wy0LJIL2.LIZ();
                                } else {
                                    fLIZ3 = 0.0f;
                                }
                                textSize = DuxUnitExtensionKt.dp2px(C604202Hd.LIZ(fLIZ3, 20));
                                float fDp2px2 = DuxUnitExtensionKt.dp2px(12);
                                TextPaint textPaint = new TextPaint();
                                textPaint.setTypeface(detailInfo.getTypeface());
                                textPaint.setTextSize(textSize);
                                while (textSize > fDp2px2 && textPaint.measureText(strLIZJ) > paddingLeft) {
                                    textSize -= DuxUnitExtensionKt.dp2px(1);
                                    textPaint.setTextSize(textSize);
                                }
                            } else {
                                textSize = detailInfo.getTextSize();
                            }
                            if (textSize > 0.0f && textSize < fDp2px) {
                                fDp2px = textSize;
                            }
                        }
                    }
                    InterfaceC829820Wa9 homeSideBarAbility4 = EzHomePage.INSTANCE.getHomeSideBarAbility();
                    if (homeSideBarAbility4 != null) {
                        homeSideBarAbility4.LJJJJI(Float.valueOf(fDp2px), this.a.b.LIZ().LIZJ, "adjust_text_size");
                    }
                }
            });
        }
    }
}
