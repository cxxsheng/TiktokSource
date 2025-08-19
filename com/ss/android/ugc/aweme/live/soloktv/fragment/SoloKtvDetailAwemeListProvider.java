package com.ss.android.ugc.aweme.live.soloktv.fragment;

import X.AbstractC1023460cdB;
import X.AbstractC1331620keD;
import X.AbstractC1331840keZ;
import X.C1331520ke3;
import X.C1331750keQ;
import X.C2234501CQz;
import X.InterfaceC1477705jg;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.soloktv.model.SoloKtvAwemeModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SoloKtvDetailAwemeListProvider extends DetailAwemeListFragment.MultiTypeDetailAwemeListProvider {
    public final String authorId;
    public final String awemeId;
    public final String singer;
    public final Long songId;
    public final String songName;

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function1 getSpanSize() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanSize(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ View onCreateHeaderView(ViewGroup viewGroup) {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$onCreateHeaderView(this, viewGroup);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ void onJumpToDetail(Aweme aweme) {
        DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$onJumpToDetail(this, aweme);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public boolean sendCustomRequest(BaseListPresenter<? extends AbstractC1023460cdB<?, ?>> baseListPresenter, int i) {
        return false;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getSinger() {
        return this.singer;
    }

    public final Long getSongId() {
        return this.songId;
    }

    public final String getSongName() {
        return this.songName;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public Function5<Integer, Integer, Integer, Boolean, Boolean, Integer> getSpanGroupIndex() {
        return (AnonymousClass1) new Function5<Integer, Integer, Integer, Boolean, Boolean, Integer>() { // from class: com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailAwemeListProvider.getSpanGroupIndex.1
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2, Integer num3, Boolean bool, Boolean bool2) {
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                int iIntValue3 = num3.intValue();
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = bool2.booleanValue();
                int i = 0;
                if (!zBooleanValue || iIntValue3 != AbstractC1331840keZ.A) {
                    if (zBooleanValue2 && iIntValue3 == 20000) {
                        if (iIntValue > 0) {
                            if (zBooleanValue) {
                                iIntValue--;
                                i = 1;
                            }
                            int i2 = i + (iIntValue / iIntValue2);
                            if (iIntValue % iIntValue2 != 0) {
                                i2++;
                            }
                            return Integer.valueOf(i2);
                        }
                    } else if (iIntValue3 != AbstractC1331840keZ.A && iIntValue3 != 20000) {
                        int i3 = iIntValue + 1;
                        if (zBooleanValue) {
                            i3--;
                            i = 1;
                        }
                        int i4 = i + (i3 / iIntValue2);
                        if (i3 % iIntValue2 != 0) {
                            i4++;
                        }
                        return Integer.valueOf(i4);
                    }
                }
                return 0;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public Function5<Integer, Integer, Integer, Boolean, Boolean, Integer> getSpanIndex() {
        return (C2432191) new Function5<Integer, Integer, Integer, Boolean, Boolean, Integer>() { // from class: com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailAwemeListProvider.getSpanIndex.1
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2, Integer num3, Boolean bool, Boolean bool2) {
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                int iIntValue3 = num3.intValue();
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = bool2.booleanValue();
                if ((zBooleanValue && iIntValue3 == AbstractC1331840keZ.A) || ((zBooleanValue2 && iIntValue3 == 20000) || iIntValue3 == AbstractC1331840keZ.A || iIntValue3 == 20000)) {
                    return 0;
                }
                if (zBooleanValue) {
                    iIntValue--;
                }
                return Integer.valueOf(iIntValue % iIntValue2);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public C1331750keQ getJumpToVideoParam(C1331750keQ c1331750keQ, Aweme aweme) {
        String aid;
        Intrinsics.checkNotNull(c1331750keQ);
        c1331750keQ.LIZ = "from_solo_ktv";
        c1331750keQ.LIZIZ = "solo_ktv_song_id";
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1331750keQ.LJFF = aid;
        return c1331750keQ;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public BaseListPresenter<? extends AbstractC1023460cdB<?, ?>> getPresenter(int i, FragmentActivity fragmentActivity) {
        BaseListPresenter<? extends AbstractC1023460cdB<?, ?>> baseListPresenter = new BaseListPresenter<>();
        baseListPresenter.bindModel(new SoloKtvAwemeModel(this.songId, this.awemeId, this.authorId, this.songName, this.singer));
        return baseListPresenter;
    }

    public final View inflateView(int i, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewLIZIZ = C2234501CQz.LIZIZ(parent.getContext(), i, parent, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider
    public AbstractC1331620keD onCreateDetailAwemeViewHolder(ViewGroup parent, int i, String str, InterfaceC1477705jg interfaceC1477705jg) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflateView = inflateView(R.layout.__res_0x7f0d21f6, parent);
        if (str == null) {
            str = "";
        }
        return new C1331520ke3(viewInflateView, str, interfaceC1477705jg);
    }

    public SoloKtvDetailAwemeListProvider(Long l, String str, String str2, String str3, String str4) {
        this.songId = l;
        this.awemeId = str;
        this.authorId = str2;
        this.songName = str3;
        this.singer = str4;
    }
}
