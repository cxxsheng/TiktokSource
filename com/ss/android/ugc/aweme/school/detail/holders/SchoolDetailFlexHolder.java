package com.ss.android.ugc.aweme.school.detail.holders;

import X.C0G0D;
import X.C858850Xfs;
import X.InterfaceC1642506Om;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.school.detail.ui.SchoolDetailFlexLayout;
import com.ss.android.ugc.aweme.school.detail.ui.SchoolFlexLayoutConfig;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes15.dex */
public final class SchoolDetailFlexHolder extends SchoolDetailFlowCommonHolder {
    public final Lazy u;
    public List<ImageUrlStruct> v;

    public final SchoolDetailFlexLayout r2() {
        Object value = this.u.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SchoolDetailFlexLayout) value;
    }

    public SchoolDetailFlexHolder() {
        super(R.layout.__res_0x7f0d459b);
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 808));
    }

    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder
    public final EventMapBuilder h2(Integer num) {
        Integer numValueOf;
        EventMapBuilder eventMapBuilderH2 = super.h2(num);
        List<ImageUrlStruct> list = this.v;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        eventMapBuilderH2.appendParam("pic_num", numValueOf);
        return eventMapBuilderH2;
    }

    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final /* bridge */ /* synthetic */ void onBind(C858850Xfs c858850Xfs, int i, List list) throws JSONException {
        onBind(c858850Xfs, i, list);
    }

    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder
    /* renamed from: o2 */
    public final void onBind(C858850Xfs item, int i, List<? extends Object> list) throws JSONException {
        List<ImageUrlStruct> list2;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        this.f = "pic";
        Aweme aweme = item.LIZ;
        if (aweme != null) {
            list2 = aweme.images;
        } else {
            list2 = null;
        }
        this.v = list2;
        View view = this.r;
        if (view != null) {
            r2().setContainer(view);
            SchoolDetailFlexLayout schoolDetailFlexLayoutR2 = r2();
            SchoolFlexLayoutConfig schoolFlexLayoutConfig = new SchoolFlexLayoutConfig();
            schoolFlexLayoutConfig.LIZ = 3;
            schoolFlexLayoutConfig.LIZIZ = 2.0f;
            schoolDetailFlexLayoutR2.setConfig(schoolFlexLayoutConfig);
            r2().setSearchFlexItem(new InterfaceC1642506Om() { // from class: X.0Xzq
                @Override // X.InterfaceC1642506Om
                public final void onClick(int i2) {
                    this.LIZ.p2(i2);
                }

                @Override // X.InterfaceC1642506Om
                public final View LIZ(int i2) {
                    ImageUrlStruct imageUrlStruct;
                    List<ImageUrlStruct> list3 = this.LIZ.v;
                    if (list3 != null && (imageUrlStruct = list3.get(i2)) != null) {
                        SmartImageView smartImageView = new SmartImageView(this.LIZ.getContext());
                        this.LIZ.getClass();
                        UrlModel urlModel = new UrlModel();
                        urlModel.setUri(imageUrlStruct.uri);
                        urlModel.setUrlList(imageUrlStruct.urlList);
                        urlModel.setWidth(Integer.valueOf(imageUrlStruct.width));
                        urlModel.setHeight(Integer.valueOf(imageUrlStruct.height));
                        FrescoHelper.LIZJ(smartImageView, urlModel);
                        smartImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new ViewGroup.LayoutParams(imageUrlStruct.width, imageUrlStruct.height));
                        return smartImageView;
                    }
                    return new View(this.LIZ.getContext());
                }
            });
            SchoolDetailFlexLayout schoolDetailFlexLayoutR22 = r2();
            schoolDetailFlexLayoutR22.setVisibility(0);
            schoolDetailFlexLayoutR22.LJIIJJI(C0G0D.LIZIZ(this.v));
        }
    }
}
