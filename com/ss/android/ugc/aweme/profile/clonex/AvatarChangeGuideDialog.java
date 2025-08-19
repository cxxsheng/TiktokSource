package com.ss.android.ugc.aweme.profile.clonex;

import X.C11B3;
import X.C1883240yzv;
import X.C1AVY;
import X.C1AVZ;
import X.C2184591AVa;
import X.C541720L6h;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes42.dex */
public final class AvatarChangeGuideDialog extends BottomSheetDialogFragment {
    public static final C2184591AVa Companion = new Object() { // from class: X.1AVa
    };
    public boolean hasEmotion;
    public CommonItemView itemAddEmotion;
    public CommonItemView itemChangeClothes;
    public CommonItemView itemMyBaby;
    public CommonItemView itemUseOriginAvatar;
    public final C1AVZ listener;
    public LinearLayout llContentList;
    public final User user;

    public final C1AVZ getListener() {
        return this.listener;
    }

    public final User getUser() {
        return this.user;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120294);
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVirtualAvatarGeneral(C541720L6h event) {
        SimpleDraweeView ivwLeft;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            C1AVY c1avy = C1AVY.b;
            User user = this.user;
            C11B3 c11b3 = C11B3.LIZ;
            if (c1avy.LIZJ(user, c11b3)) {
                UrlModel urlModelLJIIJ = c1avy.LJIIJ(this.user, c11b3);
                CommonItemView commonItemView = this.itemMyBaby;
                if (commonItemView != null && commonItemView.getIvwLeft() != null && urlModelLJIIJ != null) {
                    CommonItemView commonItemView2 = this.itemMyBaby;
                    if (commonItemView2 != null) {
                        ivwLeft = commonItemView2.getIvwLeft();
                    } else {
                        ivwLeft = null;
                    }
                    Intrinsics.checkNotNull(ivwLeft);
                    C1883240yzv.LIZ(ivwLeft, urlModelLJIIJ, "AvatarChangeGuideDialog", null);
                }
            }
        }
    }

    private final void initView(View view) {
        CommonItemView commonItemView;
        String string;
        String string2;
        SimpleDraweeView ivwLeft;
        this.itemMyBaby = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mac);
        this.itemChangeClothes = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_k_res_0x7f0a5292);
        this.itemAddEmotion = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l9e);
        this.itemUseOriginAvatar = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mfw);
        this.llContentList = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pfx);
        C1AVY c1avy = C1AVY.b;
        User user = this.user;
        C11B3 c11b3 = C11B3.LIZ;
        String string3 = null;
        if (c1avy.LIZJ(user, c11b3)) {
            UrlModel urlModelLJIIJ = c1avy.LJIIJ(this.user, c11b3);
            CommonItemView commonItemView2 = this.itemMyBaby;
            if (commonItemView2 != null && commonItemView2.getIvwLeft() != null && urlModelLJIIJ != null) {
                CommonItemView commonItemView3 = this.itemMyBaby;
                if (commonItemView3 != null) {
                    ivwLeft = commonItemView3.getIvwLeft();
                } else {
                    ivwLeft = null;
                }
                Intrinsics.checkNotNull(ivwLeft);
                C1883240yzv.LIZ(ivwLeft, urlModelLJIIJ, "AvatarChangeGuideDialog", null);
            }
        } else if (c1avy.LJ(this.user, c11b3) && (commonItemView = this.itemMyBaby) != null) {
            commonItemView.setLeftIcon(R.drawable.__res_0x7f084253);
        }
        boolean zLJIIIIZZ = c1avy.LJIIIIZZ(this.user);
        this.hasEmotion = zLJIIIIZZ;
        if (zLJIIIIZZ) {
            CommonItemView commonItemView4 = this.itemAddEmotion;
            if (commonItemView4 != null) {
                Context context = getContext();
                if (context != null) {
                    string2 = context.getString(R.string.__res_0x7f116d99);
                } else {
                    string2 = null;
                }
                commonItemView4.setLeftText(string2);
            }
            CommonItemView commonItemView5 = this.itemUseOriginAvatar;
            if (commonItemView5 != null) {
                Context context2 = getContext();
                if (context2 != null) {
                    string3 = context2.getString(R.string.__res_0x7f116d91);
                }
                commonItemView5.setLeftText(string3);
            }
            CommonItemView commonItemView6 = this.itemUseOriginAvatar;
            if (commonItemView6 != null) {
                commonItemView6.setLeftIcon(R.drawable.__res_0x7f084f8b);
            }
        } else {
            CommonItemView commonItemView7 = this.itemAddEmotion;
            if (commonItemView7 != null) {
                Context context3 = getContext();
                if (context3 != null) {
                    string = context3.getString(R.string.__res_0x7f116d8b);
                } else {
                    string = null;
                }
                commonItemView7.setLeftText(string);
            }
            CommonItemView commonItemView8 = this.itemUseOriginAvatar;
            if (commonItemView8 != null) {
                Context context4 = getContext();
                if (context4 != null) {
                    string3 = context4.getString(R.string.__res_0x7f116d9c);
                }
                commonItemView8.setLeftText(string3);
            }
            CommonItemView commonItemView9 = this.itemUseOriginAvatar;
            if (commonItemView9 != null) {
                commonItemView9.setLeftIcon(R.drawable.__res_0x7f085176);
            }
        }
        CommonItemView commonItemView10 = this.itemMyBaby;
        if (commonItemView10 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, commonItemView10, new ALambdaS930S0100000_46(this, 737));
        }
        CommonItemView commonItemView11 = this.itemChangeClothes;
        if (commonItemView11 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, commonItemView11, new ALambdaS930S0100000_46(this, 738));
        }
        CommonItemView commonItemView12 = this.itemAddEmotion;
        if (commonItemView12 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, commonItemView12, new ALambdaS930S0100000_46(this, 739));
        }
        CommonItemView commonItemView13 = this.itemUseOriginAvatar;
        if (commonItemView13 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, commonItemView13, new ALambdaS930S0100000_46(this, 740));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    public AvatarChangeGuideDialog(User user, C1AVZ listener) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.user = user;
        this.listener = listener;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a4f, viewGroup, false);
    }
}
