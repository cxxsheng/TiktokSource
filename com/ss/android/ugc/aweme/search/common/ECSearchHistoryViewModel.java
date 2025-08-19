package com.ss.android.ugc.aweme.search.common;

import X.AbstractC621880OKp;
import X.C0OBI;
import X.C0OBM;
import X.C0OBN;
import X.C1183440gnD;
import X.C621390OIs;
import Y.AConsumerS101S0100000_14;
import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.impl.CommonSearchServiceImpl;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECSearchHistoryViewModel extends C1183440gnD {
    public String b;
    public String c;
    public final QLiveData<List<C0OBI>> d;
    public final QLiveData<Boolean> e;
    public final QLiveData<String> f;
    public ECSearchParam g;
    public final ICommonSearchService h;

    public ECSearchHistoryViewModel() {
        ICommonSearchService iCommonSearchServiceLJFF;
        super(0);
        this.b = "";
        this.c = "unknown";
        this.d = new QLiveData<>();
        this.e = new QLiveData<>();
        this.f = new QLiveData<>();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommonSearchService.class, false);
        if (serviceFromMap != null) {
            iCommonSearchServiceLJFF = (ICommonSearchService) serviceFromMap;
        } else {
            iCommonSearchServiceLJFF = CommonSearchServiceImpl.LJFF();
        }
        this.h = iCommonSearchServiceLJFF;
    }

    public final void Zk1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0OBN c0obn = C0OBM.LIZIZ;
        c0obn.LIZ().LIZIZ(context);
        c0obn.LIZ().LIZJ(this.c, this.b).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 578), 129));
    }

    public final void Yk1(String actionType, String str, String str2) {
        String groupId;
        String authorId;
        String enterFrom;
        String enterFromMethod;
        String enterFromSecond;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        AbstractC621880OKp<C621390OIs> abstractC621880OKp = new AbstractC621880OKp<C621390OIs>() { // from class: X.0OIs
        };
        if (str == null) {
            str = "";
        }
        abstractC621880OKp.LIZJ("order", str);
        ECSearchParam eCSearchParam = this.g;
        String roomId = null;
        if (eCSearchParam != null) {
            groupId = eCSearchParam.getGroupId();
        } else {
            groupId = null;
        }
        abstractC621880OKp.LIZJ("group_id", groupId);
        ECSearchParam eCSearchParam2 = this.g;
        if (eCSearchParam2 != null) {
            authorId = eCSearchParam2.getAuthorId();
        } else {
            authorId = null;
        }
        abstractC621880OKp.LIZJ("author_id", authorId);
        ECSearchParam eCSearchParam3 = this.g;
        if (eCSearchParam3 != null) {
            enterFrom = eCSearchParam3.getEnterFrom();
        } else {
            enterFrom = null;
        }
        abstractC621880OKp.LIZJ("enter_from", enterFrom);
        ECSearchParam eCSearchParam4 = this.g;
        if (eCSearchParam4 != null) {
            enterFromMethod = eCSearchParam4.getEnterFromMethod();
        } else {
            enterFromMethod = null;
        }
        abstractC621880OKp.LIZJ("enter_from_method", enterFromMethod);
        ECSearchParam eCSearchParam5 = this.g;
        if (eCSearchParam5 != null) {
            enterFromSecond = eCSearchParam5.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        abstractC621880OKp.LIZJ("enter_from_second", enterFromSecond);
        ECSearchParam eCSearchParam6 = this.g;
        if (eCSearchParam6 != null) {
            roomId = eCSearchParam6.getRoomId();
        }
        abstractC621880OKp.LIZJ("room_id", roomId);
        abstractC621880OKp.LIZJ("action_type", actionType);
        abstractC621880OKp.LIZJ("search_keyword", str2);
        abstractC621880OKp.LIZLLL();
    }
}
