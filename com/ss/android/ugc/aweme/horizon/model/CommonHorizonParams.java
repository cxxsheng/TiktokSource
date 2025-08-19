package com.ss.android.ugc.aweme.horizon.model;

import X.InterfaceC1659110tAQ;
import X.InterfaceC1660360tCR;
import androidx.fragment.app.Fragment;
import com.bytedance.android.horizon.base.model.HorizonConfig;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CommonHorizonParams extends HorizonParams {
    public CommonHorizonModel LJIJ;
    public Fragment LJIJI;
    public String LJIJJ;
    public Aweme LJIJJLI;
    public InterfaceC1660360tCR LJJ;
    public ICommonHorizonView LJJI;
    public IPlayerContext LJJIFFI;
    public InterfaceC1659110tAQ LJJII;
    public HorizonImageLoadListener LJJIII;
    public QContext LJJIIZ;
    public List<HorizonStruct> LJIL = new ArrayList();
    public int LJJIIJ = -1;
    public int LJJIIJZLJL = -1;

    @Override // com.bytedance.android.horizon.base.model.HorizonParams
    public final List<HorizonStruct> LIZJ() {
        return this.LJIL;
    }

    public final Aweme getAweme() {
        return this.LJIJJLI;
    }

    public final ICommonHorizonView getCommonHorizonView() {
        return this.LJJI;
    }

    public final String getEventType() {
        return this.LJIJJ;
    }

    public final Fragment getFeedItemFragment() {
        return this.LJIJI;
    }

    public final IPlayerContext getPlayerContext() {
        return this.LJJIFFI;
    }

    @Override // com.bytedance.android.horizon.base.model.HorizonParams
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public final CommonHorizonConfig LIZIZ() {
        CommonHorizonConfig commonHorizonConfig;
        HorizonConfig horizonConfig = this.LJI;
        if (!(horizonConfig instanceof CommonHorizonConfig) || (commonHorizonConfig = (CommonHorizonConfig) horizonConfig) == null) {
            return CommonHorizonConfig.LJJL;
        }
        return commonHorizonConfig;
    }

    public final void setEventType(String str) {
        this.LJIJJ = str;
    }

    public final void setPlayerContext(IPlayerContext iPlayerContext) {
        this.LJJIFFI = iPlayerContext;
    }

    @Override // com.bytedance.android.horizon.base.model.HorizonParams
    public final void LJFF(List<HorizonStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LJIL = list;
    }
}
