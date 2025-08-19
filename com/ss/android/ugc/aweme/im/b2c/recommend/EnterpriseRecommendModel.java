package com.ss.android.ugc.aweme.im.b2c.recommend;

import X.C0FTY;
import X.C1831510xeU;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.b2c.api.B2cApi;
import com.ss.android.ugc.aweme.im.b2c.api.EPRecommendList;
import com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel;
import com.ss.android.ugc.aweme.im.sdk.common.ListViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS259S0300000_36;
import kotlin.jvm.internal.ALambdaS84S0201000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class EnterpriseRecommendModel extends ListViewModel<C0FTY> {
    public static final /* synthetic */ int n = 0;
    public volatile long e;
    public int f;
    public boolean g = true;
    public boolean h = true;
    public boolean i = true;
    public final List<C0FTY> j = new ArrayList();
    public final C0FTY k;
    public final C0FTY l;

    /* renamed from: m, reason: collision with root package name */
    public final C0FTY f10438m;

    public EnterpriseRecommendModel() {
        C0FTY c0fty = new C0FTY();
        c0fty.LIZ = 3;
        this.k = c0fty;
        C0FTY c0fty2 = new C0FTY();
        c0fty2.LIZ = 1;
        this.l = c0fty2;
        C0FTY c0fty3 = new C0FTY();
        c0fty3.LIZ = 4;
        this.f10438m = c0fty3;
    }

    public final void kl1() {
        if (!this.h && !this.i) {
            ((ArrayList) this.j).clear();
            return;
        }
        if (!this.i) {
            if (((ArrayList) this.j).contains(this.f10438m)) {
                ((ArrayList) this.j).remove(this.f10438m);
            }
            ((ArrayList) this.j).add(0, this.f10438m);
            if (((ArrayList) this.j).contains(this.l)) {
                ((ArrayList) this.j).remove(this.l);
            }
            ((ArrayList) this.j).add(0, this.l);
        } else {
            if (((ArrayList) this.j).contains(this.f10438m)) {
                ((ArrayList) this.j).remove(this.f10438m);
            }
        }
        if (!this.h) {
            if (((ArrayList) this.j).contains(this.k)) {
                ((ArrayList) this.j).remove(this.k);
            }
            ((ArrayList) this.j).add(0, this.k);
            return;
        }
        if (!((ArrayList) this.j).contains(this.k)) {
            return;
        }
        ((ArrayList) this.j).remove(this.k);
    }

    public final void ll1(final FragmentActivity activity, final boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (z) {
            if (!this.g) {
                return;
            } else {
                fl1();
            }
        } else {
            this.e = 0L;
            this.f = 0;
            il1();
        }
        C1831510xeU.LIZJ(((B2cApi) C1831510xeU.LIZ(B2cApi.class)).recommendList(ImApiDyeHelper.LIZ(false), 20, Integer.valueOf((int) this.e), 1, Integer.valueOf(this.f)), new ApiObserver<EPRecommendList>(activity) { // from class: X.0yQk
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                if (z) {
                    this.el1(e);
                    return;
                }
                EnterpriseRecommendModel enterpriseRecommendModel = this;
                enterpriseRecommendModel.i = false;
                enterpriseRecommendModel.hl1(e);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(EPRecommendList ePRecommendList) {
                Integer numValueOf;
                List<User> userList;
                EPRecommendList ePRecommendList2 = ePRecommendList;
                if (ePRecommendList2 != null && ePRecommendList2.status_code == 0) {
                    Long cursor = ePRecommendList2.getCursor();
                    if (cursor != null) {
                        this.e = cursor.longValue();
                    }
                    Boolean hasMore = ePRecommendList2.getHasMore();
                    if (hasMore != null) {
                        this.g = hasMore.booleanValue();
                    }
                    Integer totalCount = ePRecommendList2.getTotalCount();
                    if (totalCount != null) {
                        this.f = totalCount.intValue();
                    }
                    if (z) {
                        List<User> userList2 = ePRecommendList2.getUserList();
                        if (userList2 != null) {
                            EnterpriseRecommendModel enterpriseRecommendModel = this;
                            for (User user : userList2) {
                                Intrinsics.checkNotNullParameter(user, "<this>");
                                C0FTY c0fty = new C0FTY();
                                c0fty.LIZ = 2;
                                c0fty.LIZIZ = user;
                                if (!((ArrayList) enterpriseRecommendModel.j).contains(c0fty)) {
                                    ((ArrayList) enterpriseRecommendModel.j).add(c0fty);
                                }
                            }
                        }
                        EnterpriseRecommendModel enterpriseRecommendModel2 = this;
                        enterpriseRecommendModel2.gl1(enterpriseRecommendModel2.j, enterpriseRecommendModel2.g);
                        return;
                    }
                    ((ArrayList) this.j).clear();
                    if (ePRecommendList2.getUserList() == null || ((userList = ePRecommendList2.getUserList()) != null && userList.size() == 0)) {
                        EnterpriseRecommendModel enterpriseRecommendModel3 = this;
                        enterpriseRecommendModel3.i = false;
                        enterpriseRecommendModel3.kl1();
                    } else {
                        EnterpriseRecommendModel enterpriseRecommendModel4 = this;
                        ((ArrayList) enterpriseRecommendModel4.j).add(enterpriseRecommendModel4.l);
                        List<User> userList3 = ePRecommendList2.getUserList();
                        if (userList3 != null) {
                            EnterpriseRecommendModel enterpriseRecommendModel5 = this;
                            for (User user2 : userList3) {
                                Intrinsics.checkNotNullParameter(user2, "<this>");
                                C0FTY c0fty2 = new C0FTY();
                                c0fty2.LIZ = 2;
                                c0fty2.LIZIZ = user2;
                                if (!((ArrayList) enterpriseRecommendModel5.j).contains(c0fty2)) {
                                    ((ArrayList) enterpriseRecommendModel5.j).add(c0fty2);
                                }
                            }
                        }
                        EnterpriseRecommendModel enterpriseRecommendModel6 = this;
                        enterpriseRecommendModel6.i = true;
                        enterpriseRecommendModel6.kl1();
                    }
                    EnterpriseRecommendModel enterpriseRecommendModel7 = this;
                    enterpriseRecommendModel7.jl1(enterpriseRecommendModel7.j, enterpriseRecommendModel7.g);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("result is null or code = ");
                if (ePRecommendList2 != null) {
                    numValueOf = Integer.valueOf(ePRecommendList2.status_code);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                Exception exc = new Exception(StringBuilderCache.release(sb));
                if (z) {
                    this.el1(exc);
                    return;
                }
                EnterpriseRecommendModel enterpriseRecommendModel8 = this;
                enterpriseRecommendModel8.i = false;
                enterpriseRecommendModel8.hl1(exc);
            }
        }, null);
    }

    public final void ml1(FragmentActivity activity, int i, C0FTY data) {
        String secUid;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        User user = data.LIZIZ;
        if (user != null) {
            secUid = user.getSecUid();
        } else {
            secUid = null;
        }
        nl1(activity, secUid, false, new ALambdaS84S0201000_36(this, i, data, 0));
    }

    public final void ol1(FragmentActivity activity, C0FTY data, Function1<? super Integer, Unit> function1) {
        String secUid;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        User user = data.LIZIZ;
        if (user != null) {
            secUid = user.getSecUid();
        } else {
            secUid = null;
        }
        nl1(activity, secUid, true, new ALambdaS259S0300000_36(this, (EnterpriseRecommendModel) function1, (Function1<? super Integer, Unit>) data, (C0FTY) 2));
    }

    public static void nl1(final FragmentActivity fragmentActivity, String str, boolean z, final Function1 function1) {
        int i;
        if (str != null && !TextUtils.isEmpty(str)) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            C1831510xeU.LIZJ(((B2cApi) C1831510xeU.LIZ(B2cApi.class)).removeRecommendList(ImApiDyeHelper.LIZ(false), str, i), new ApiObserver<BaseResponse>(fragmentActivity) { // from class: X.0UYE
                @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onError(e);
                    function1.invoke(Boolean.FALSE);
                }

                @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                public final void LIZJ(BaseResponse baseResponse) {
                    boolean z2;
                    BaseResponse baseResponse2 = baseResponse;
                    Function1<Boolean, Unit> function12 = function1;
                    if (baseResponse2 != null && baseResponse2.status_code == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    function12.invoke(Boolean.valueOf(z2));
                }
            }, null);
            return;
        }
        function1.invoke(Boolean.FALSE);
    }
}
