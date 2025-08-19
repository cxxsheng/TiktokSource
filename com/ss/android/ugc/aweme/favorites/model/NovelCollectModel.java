package com.ss.android.ugc.aweme.favorites.model;

import X.AbstractC1023460cdB;
import Y.AConsumerS97S0100000_9;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.novel.NovelProfileService;
import com.bytedance.novel.open_novel_api.profile.INovelProfileService;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.favorites.api.NovelApi;
import com.ss.android.ugc.aweme.profile.model.NovelCollectStruct;
import com.ss.android.ugc.aweme.profile.model.NovelListCollectionResponse;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NovelCollectModel extends AbstractC1023460cdB<NovelCollectStruct, NovelListCollectionResponse> {
    public final String a;
    public String b;
    public final int c;
    public int d;

    public NovelCollectModel() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<NovelCollectStruct> getItems() {
        NovelListCollectionResponse novelListCollectionResponse = (NovelListCollectionResponse) this.mData;
        if (novelListCollectionResponse != null) {
            return novelListCollectionResponse.LJJLIIIJLJLI();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        NovelListCollectionResponse novelListCollectionResponse = (NovelListCollectionResponse) this.mData;
        if (novelListCollectionResponse == null || novelListCollectionResponse.getHasMore() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        int cursor;
        Intrinsics.checkNotNullParameter(params, "params");
        resetLoadingStatus(null);
        String str = getmUid();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = getmSecUid();
        if (str3 != null) {
            str2 = str3;
        }
        NovelListCollectionResponse novelListCollectionResponse = (NovelListCollectionResponse) this.mData;
        if (novelListCollectionResponse != null) {
            cursor = novelListCollectionResponse.getCursor();
        } else {
            cursor = 0;
        }
        LJIILIIL(cursor, this.c, this.d, str, str2, this.a, this.b);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        resetLoadingStatus(null);
        String str = getmUid();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = getmSecUid();
        if (str3 != null) {
            str2 = str3;
        }
        LJIILIIL(0, this.c, this.d, str, str2, this.a, this.b);
    }

    public NovelCollectModel(String str, String str2) {
        setUid(str);
        setSecUid(str2);
        this.a = "mine_tab_collect";
        this.b = "click_video_history_list";
        this.c = 10;
    }

    public static void LJIIJJI(Activity activity, NovelCollectStruct novelCollectStruct, final Function1 function1) {
        int iIntValue;
        String bookId;
        Integer bookShelfType;
        if (novelCollectStruct != null && (bookShelfType = novelCollectStruct.getBookShelfType()) != null) {
            iIntValue = bookShelfType.intValue();
        } else {
            iIntValue = 0;
        }
        INovelProfileService iNovelProfileServiceLJ = NovelProfileService.LJ();
        if (iNovelProfileServiceLJ != null) {
            if (novelCollectStruct != null) {
                bookId = novelCollectStruct.getBookId();
            } else {
                bookId = null;
            }
            iNovelProfileServiceLJ.deleteBookFormCollection(activity, bookId, iIntValue, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.favorites.model.NovelCollectModel$deleteBookFormCollection$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    boolean zBooleanValue = bool.booleanValue();
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.valueOf(zBooleanValue));
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILIIL(int i, int i2, int i3, String uid, String secUid, String enterFrom, String parentEnterFrom) {
        T t2;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(parentEnterFrom, "parentEnterFrom");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (i3 != 5) {
                t2 = ProfileManager.VERSION;
            } else {
                t2 = "0";
            }
            callResult.value = t2;
        }
        String str = (String) callScope.getCallResult().value;
        NovelApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(true).createBuilder(CommonConstants.LIZ).build().create(NovelApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Observable<NovelListCollectionResponse> observableSubscribeOn = ((NovelApi) objCreate).fetchNovelCollect(uid, secUid, i, i2, enterFrom, parentEnterFrom, str, i3).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS922S0100000_38(this, 314), 18), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 172), 18));
    }
}
