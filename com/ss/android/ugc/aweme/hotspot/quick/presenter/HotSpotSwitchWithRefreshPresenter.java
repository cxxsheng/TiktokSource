package com.ss.android.ugc.aweme.hotspot.quick.presenter;

import X.AbstractC1319510kKg;
import X.C1319610kKq;
import X.C1319820kLB;
import X.C1320070kLa;
import X.C1320120kLf;
import X.C895903Vi;
import X.InterfaceC1181330gjo;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailPageFragment;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS204S1100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class HotSpotSwitchWithRefreshPresenter extends AbstractC1319510kKg {
    public HotSpotMainViewModel a;
    public C1319820kLB b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1319510kKg
    public final void U(C1319820kLB hotSpotDetailPageContext) {
        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
        this.b = hotSpotDetailPageContext;
        EventBusWrapper.register(this);
        this.a = hotSpotDetailPageContext.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSwitchWithRefresh(C895903Vi c895903Vi) {
        JSONObject jSONObjectOptJSONObject;
        Integer numValueOf;
        HotSpotParam hotSpotParamTW;
        String value;
        C1319610kKq c1319610kKq;
        MutableLiveData<HotSpotBoardTabStruct> mutableLiveData;
        HotSpotBoardTabStruct value2;
        Integer numValueOf2;
        C1319820kLB c1319820kLB;
        C1320070kLa c1320070kLa;
        MutableLiveData mutableLiveData2;
        CopyOnWriteArrayList copyOnWriteArrayList;
        C1319610kKq c1319610kKq2;
        MutableLiveData<String> mutableLiveData3;
        FeedParam feedParam;
        HotSpotDetailPageFragment hotSpotDetailPageFragment;
        FragmentActivity fragmentActivity;
        if (c895903Vi != null) {
            c895903Vi.toString();
            if (this.a == null || this.b == null) {
                return;
            }
            JSONObject jSONObject = c895903Vi.LIZIZ;
            if (!TextUtils.equals("enterHotspotFeed", jSONObject.optString("eventName")) || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
                return;
            }
            String strOptString = jSONObjectOptJSONObject.optString("word");
            String strOptString2 = jSONObjectOptJSONObject.optString("sentence_id");
            String strOptString3 = jSONObjectOptJSONObject.optString("previous_page_id");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            C1319820kLB c1319820kLB2 = this.b;
            Object obj = null;
            if (c1319820kLB2 != null && (fragmentActivity = c1319820kLB2.b) != null) {
                numValueOf = Integer.valueOf(fragmentActivity.hashCode());
            } else {
                numValueOf = null;
            }
            if (!TextUtils.equals(String.valueOf(numValueOf), strOptString3)) {
                return;
            }
            Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
            if (activityLIZIZ instanceof InterfaceC1181330gjo) {
                activityLIZIZ.finish();
            }
            C1319820kLB c1319820kLB3 = this.b;
            if (c1319820kLB3 != null && (hotSpotDetailPageFragment = c1319820kLB3.a) != null) {
                hotSpotParamTW = hotSpotDetailPageFragment.tW();
            } else {
                hotSpotParamTW = null;
            }
            if (hotSpotParamTW != null) {
                hotSpotParamTW.setBoardType(0);
                hotSpotParamTW.setBoardSubType("");
                hotSpotParamTW.setSentenceId(String.valueOf(strOptString2));
                hotSpotParamTW.setEnterFrom("search");
                hotSpotParamTW.setWordType(0);
                hotSpotParamTW.setPreviousPage("search");
                hotSpotParamTW.setFromNewNearbyTag(false);
                hotSpotParamTW.setTrending(Boolean.FALSE);
                hotSpotParamTW.setEnterMethod("");
            }
            C1319820kLB c1319820kLB4 = this.b;
            if (c1319820kLB4 != null && (feedParam = c1319820kLB4.c) != null) {
                feedParam.setSearchKeyword(strOptString);
            }
            C1319820kLB c1319820kLB5 = this.b;
            if (c1319820kLB5 != null && (c1319610kKq2 = c1319820kLB5.h) != null && (mutableLiveData3 = c1319610kKq2.v) != null) {
                value = mutableLiveData3.getValue();
            } else {
                value = null;
            }
            if (TextUtils.equals(value, strOptString)) {
                return;
            }
            C1319820kLB c1319820kLB6 = this.b;
            if (c1319820kLB6 != null && (c1319610kKq = c1319820kLB6.h) != null && (mutableLiveData = c1319610kKq.y) != null && (value2 = mutableLiveData.getValue()) != null && (numValueOf2 = Integer.valueOf(value2.getMBoardType())) != null && numValueOf2.intValue() == 0 && (c1319820kLB = this.b) != null && (c1320070kLa = c1319820kLB.g) != null && (mutableLiveData2 = c1320070kLa.s) != null && (copyOnWriteArrayList = (CopyOnWriteArrayList) mutableLiveData2.getValue()) != null) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    HotSearchItem hotSearchItem = (HotSearchItem) next;
                    if (TextUtils.equals(hotSearchItem.getWord(), strOptString) && hotSearchItem.getParentWord() == null) {
                        obj = next;
                        break;
                    }
                }
                HotSearchItem hotSearchItem2 = (HotSearchItem) obj;
                if (hotSearchItem2 != null) {
                    HotSpotMainViewModel hotSpotMainViewModel = this.a;
                    if (hotSpotMainViewModel != null) {
                        Intrinsics.checkNotNull(strOptString);
                        HotSpotMainViewModel.ml1(hotSpotMainViewModel, strOptString, hotSearchItem2, "", true, false, 16);
                        return;
                    }
                    return;
                }
            }
            HotSpotMainViewModel hotSpotMainViewModel2 = this.a;
            if (hotSpotMainViewModel2 != null) {
                Intrinsics.checkNotNull(strOptString);
                Intrinsics.checkNotNull(strOptString2);
                HotSpotBoardTabStruct hotSpotBoardTabStruct = new HotSpotBoardTabStruct();
                hotSpotBoardTabStruct.setMBoardType(0);
                hotSpotMainViewModel2.Yk1(new C1320120kLf(strOptString, null, strOptString2, null, hotSpotBoardTabStruct, false, null, 0, 0, 1002), true, false, new ALambdaS204S1100000_28(this, strOptString, 6));
            }
        }
    }
}
