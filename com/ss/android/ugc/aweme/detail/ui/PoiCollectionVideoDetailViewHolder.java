package com.ss.android.ugc.aweme.detail.ui;

import X.C14HE;
import X.InterfaceC2223408gf;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiCollectionVideoDetailViewHolder extends PoiExclusiveViewHolder {
    public InterfaceC2223408gf k4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final String getCollectionType() {
        return "collection";
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.PoiExclusiveViewHolder
    public final View LJLJI() {
        InterfaceC2223408gf interfaceC2223408gf = this.k4;
        if (interfaceC2223408gf != null) {
            return interfaceC2223408gf.getView();
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCollectionVideoDetailViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJJJJ(ViewGroup viewGroup) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (this.k4 == null) {
            IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
            Context context = this.I;
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.k4 = iPoiCreateInstanceServiceLJJJJIZL.LJJIJIIJI(context);
        }
        InterfaceC2223408gf interfaceC2223408gf = this.k4;
        if (interfaceC2223408gf != null) {
            interfaceC2223408gf.setClickListener(new ACListenerS42S0100000_4(this, 219));
            if (viewGroup != null) {
                View view = interfaceC2223408gf.getView();
                int iDip2Px = (int) UIUtils.dip2Px(this.I, 58.0f);
                if (viewGroup instanceof RelativeLayout) {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(UIUtils.getScreenWidth(this.I), -2);
                    layoutParams.addRule(12);
                    marginLayoutParams = layoutParams;
                    if (C14HE.LJIJ <= 0) {
                        InterfaceC2223408gf interfaceC2223408gf2 = this.k4;
                        marginLayoutParams = layoutParams;
                        if (interfaceC2223408gf2 != null) {
                            interfaceC2223408gf2.I(iDip2Px);
                            marginLayoutParams = layoutParams;
                        }
                    }
                } else if (viewGroup instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams2.gravity = 80;
                    marginLayoutParams = layoutParams2;
                    if (C14HE.LJIJ <= 0) {
                        InterfaceC2223408gf interfaceC2223408gf3 = this.k4;
                        marginLayoutParams = layoutParams2;
                        if (interfaceC2223408gf3 != null) {
                            interfaceC2223408gf3.I(iDip2Px);
                            marginLayoutParams = layoutParams2;
                        }
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(UIUtils.getScreenWidth(this.I), -2);
                    marginLayoutParams = marginLayoutParams2;
                    if (C14HE.LJIJ <= 0) {
                        InterfaceC2223408gf interfaceC2223408gf4 = this.k4;
                        marginLayoutParams = marginLayoutParams2;
                        if (interfaceC2223408gf4 != null) {
                            interfaceC2223408gf4.I(iDip2Px);
                            marginLayoutParams = marginLayoutParams2;
                        }
                    }
                }
                viewGroup.addView(view, marginLayoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        PoiStruct poiStruct;
        super.bind(aweme, i);
        InterfaceC2223408gf interfaceC2223408gf = this.k4;
        if (interfaceC2223408gf != null) {
            if (aweme != null) {
                poiStruct = aweme.getPoiStruct();
            } else {
                poiStruct = null;
            }
            interfaceC2223408gf.LIZ(poiStruct);
        }
    }
}
