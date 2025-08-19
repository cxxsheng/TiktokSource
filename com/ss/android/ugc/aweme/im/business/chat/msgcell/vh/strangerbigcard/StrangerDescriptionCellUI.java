package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard;

import X.C05I4;
import X.C1710880uVv;
import X.C1750750vYE;
import X.C2234501CQz;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class StrangerDescriptionCellUI extends AbsCellUI<StrangerDescriptionState> {
    public List<C1750750vYE> lastShowTagInfo;
    public DuxTextView signature;
    public DuxTextView status;
    public LinearLayout tagLinearLayout;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.l_j_res_0x7f0a5291;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.signature = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.y_c);
        this.status = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.y_d);
        this.tagLinearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.y_g);
    }

    private final boolean isTagChange(List<C1750750vYE> list) {
        Integer numValueOf;
        Integer numValueOf2;
        String strLIZ;
        String strLIZIZ;
        C1750750vYE c1750750vYE;
        C1750750vYE c1750750vYE2;
        List<C1750750vYE> list2 = this.lastShowTagInfo;
        if (list2 != null) {
            numValueOf = Integer.valueOf(list2.size());
        } else {
            numValueOf = null;
        }
        if (list != null) {
            numValueOf2 = Integer.valueOf(list.size());
        } else {
            numValueOf2 = null;
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
            return true;
        }
        List<C1750750vYE> list3 = this.lastShowTagInfo;
        if (list3 != null) {
            int i = 0;
            for (Object obj : list3) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1750750vYE c1750750vYE3 = (C1750750vYE) obj;
                String strLIZ2 = c1750750vYE3.LIZ();
                if (list != null && (c1750750vYE2 = (C1750750vYE) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
                    strLIZ = c1750750vYE2.LIZ();
                } else {
                    strLIZ = null;
                }
                if (Intrinsics.areEqual(strLIZ2, strLIZ)) {
                    String strLIZIZ2 = c1750750vYE3.LIZIZ();
                    if (list != null && (c1750750vYE = (C1750750vYE) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
                        strLIZIZ = c1750750vYE.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    if (Intrinsics.areEqual(strLIZIZ2, strLIZIZ)) {
                        i = i2;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (C1710880uVv.LIZ()) {
            View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19dd, itemView, false, -1);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.widget.LinearLayout");
            return viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19dd, itemView, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void setImgToTextView(DuxTextView duxTextView, Bitmap bitmap) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getMHolderContext().getContext().getResources(), bitmap);
        bitmapDrawable.setBounds(0, 0, DuxUnitExtensionKt.dp2px(12), DuxUnitExtensionKt.dp2px(12));
        duxTextView.setCompoundDrawablePadding(DuxUnitExtensionKt.dp2px(4));
        duxTextView.setCompoundDrawables(bitmapDrawable, null, null, null);
    }

    private final void setTagImage(final DuxTextView duxTextView, String str) {
        if (str == null) {
            return;
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setAlpha(0);
        duxTextView.setCompoundDrawablesWithIntrinsicBounds(shapeDrawable, (Drawable) null, (Drawable) null, (Drawable) null);
        duxTextView.setCompoundDrawablePadding((int) UIUtils.dip2Px(getMHolderContext().getContext(), 4.0f));
        LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(str);
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.with(getMHolderContext().getContext());
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.resize(DuxUnitExtensionKt.dp2px(12), DuxUnitExtensionKt.dp2px(12));
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.loadBitmap(new DummyImageLoadListener() { // from class: X.0vYF
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                if (bitmap != null) {
                    this.a.setImgToTextView(duxTextView, bitmap);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((StrangerDescriptionState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(StrangerDescriptionState state, int i, List<? extends Object> payloads) {
        boolean z;
        int iDp2px;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        boolean z2 = true;
        int i2 = 8;
        if (TextUtils.isEmpty(state.getSignature())) {
            DuxTextView duxTextView = this.signature;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
            z = false;
        } else {
            DuxTextView duxTextView2 = this.signature;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            DuxTextView duxTextView3 = this.signature;
            if (duxTextView3 != null) {
                duxTextView3.setText(state.getSignature());
            }
            z = true;
        }
        if (TextUtils.isEmpty(state.getStatus())) {
            DuxTextView duxTextView4 = this.status;
            if (duxTextView4 != null) {
                duxTextView4.setVisibility(8);
            }
        } else {
            DuxTextView duxTextView5 = this.status;
            if (duxTextView5 != null) {
                duxTextView5.setVisibility(0);
            }
            DuxTextView duxTextView6 = this.status;
            if (duxTextView6 != null) {
                duxTextView6.setText(state.getStatus());
            }
            z = true;
        }
        List<C1750750vYE> tagList = state.getTagList();
        if (tagList != null && tagList.size() > 0) {
            LinearLayout linearLayout = this.tagLinearLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        } else {
            LinearLayout linearLayout2 = this.tagLinearLayout;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            z2 = z;
        }
        if (isTagChange(state.getTagList())) {
            LinearLayout linearLayout3 = this.tagLinearLayout;
            if (linearLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
            }
            List<C1750750vYE> tagList2 = state.getTagList();
            if (tagList2 != null) {
                int i3 = 0;
                for (Object obj : tagList2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C1750750vYE c1750750vYE = (C1750750vYE) obj;
                    if (i3 == 0) {
                        iDp2px = DuxUnitExtensionKt.dp2px(6);
                    } else {
                        iDp2px = 0;
                    }
                    if (!TextUtils.isEmpty(c1750750vYE.LIZIZ())) {
                        int iDp2px2 = DuxUnitExtensionKt.dp2px(6);
                        String strLIZIZ = c1750750vYE.LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        DuxTextView tagTextView = getTagTextView(iDp2px, iDp2px2, strLIZIZ, state.getTagDrawable(), state.getTagTextColorRes());
                        setTagImage(tagTextView, c1750750vYE.LIZ());
                        LinearLayout linearLayout4 = this.tagLinearLayout;
                        if (linearLayout4 != null) {
                            linearLayout4.addView(tagTextView);
                        }
                    }
                    i3 = i4;
                }
            }
            this.lastShowTagInfo = state.getTagList();
        }
        View mMyView = getMMyView();
        if (mMyView != null) {
            if (z2) {
                i2 = 0;
            }
            mMyView.setVisibility(i2);
        }
    }

    private final DuxTextView getTagTextView(int i, int i2, String str, Drawable drawable, Integer num) {
        Drawable drawableMutate;
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        DuxTextView duxTextView = new DuxTextView(getMHolderContext().getContext(), null, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, DuxUnitExtensionKt.dp2px(20));
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
        duxTextView.setGravity(17);
        duxTextView.setMaxLines(1);
        duxTextView.setIncludeFontPadding(false);
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        if (drawable != null && (constantState = drawable.getConstantState()) != null && (drawableNewDrawable = constantState.newDrawable()) != null) {
            drawableMutate = drawableNewDrawable.mutate();
        } else {
            drawableMutate = null;
        }
        duxTextView.setBackground(drawableMutate);
        duxTextView.setTextSpec(DuxTextView.TextSpec.T1S);
        if (num != null) {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), num.intValue()));
        }
        duxTextView.setText(str);
        duxTextView.setPadding(DuxUnitExtensionKt.dp2px(4), 0, DuxUnitExtensionKt.dp2px(4), 0);
        return duxTextView;
    }
}
