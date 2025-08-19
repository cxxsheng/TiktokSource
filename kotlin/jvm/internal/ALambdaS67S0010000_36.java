package kotlin.jvm.internal;

import X.C1750490vXo;
import X.C1838770xqC;
import X.C1848800y6N;
import X.C1851220yAH;
import X.C1853290yDc;
import X.C1853310yDe;
import X.C1853330yDg;
import X.C1859610yNo;
import X.C1859620yNp;
import X.C1860330yOy;
import X.C20433614qh;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.ies.im.core.client.StrangerBoxModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes31.dex */
public class ALambdaS67S0010000_36 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS67S0010000_36 aLambdaS67S0010000_36) throws JSONException {
        XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
        boolean z = aLambdaS67S0010000_36.z0;
        xrFeedShareSceneManager.getClass();
        XrFeedShareSceneManager.LIZ(false, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS67S0010000_36 aLambdaS67S0010000_36) {
        boolean z;
        if (C1838770xqC.LIZ() && !aLambdaS67S0010000_36.z0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS67S0010000_36 aLambdaS67S0010000_36) {
        boolean z;
        if (C1838770xqC.LIZ() && !aLambdaS67S0010000_36.z0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS67S0010000_36 aLambdaS67S0010000_36) {
        NoticeSessionUtilsKt.LIZIZ(C1853290yDc.LIZ, "FamiliarTopDataManager_refreshUI", 300L, new ALambdaS67S0010000_36(aLambdaS67S0010000_36.z0, 5));
        if (C1853290yDc.LIZIZ) {
            C1853290yDc.LIZIZ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS67S0010000_36 aLambdaS67S0010000_36) {
        if (!aLambdaS67S0010000_36.z0) {
            C1851220yAH.LIZ.getClass();
            C1851220yAH.LIZIZ.clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS67S0010000_36 aLambdaS67S0010000_36) {
        String str;
        StrangerBoxModelImpl strangerBoxModelImplLIZ = C1860330yOy.LIZ();
        IRequestListener<Boolean> iRequestListener = new IRequestListener<Boolean>() { // from class: X.0yIU
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError imError) {
                Intrinsics.checkNotNullParameter(imError, "imError");
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Boolean bool) {
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().getUidKeva().storeLong("stranger_box_last_msg_ts", 0L);
                C1853530yE0.LIZLLL();
            }
        };
        strangerBoxModelImplLIZ.getClass();
        C20433614qh.LJIJJ().LLILII(iRequestListener);
        if (aLambdaS67S0010000_36.z0) {
            str = "slide_left";
        } else {
            str = "click";
        }
        C1859610yNo.LIZJ(new C1859620yNp("chat_delete_click", str, "inner_message", "", "陌生人消息", "", "", false, true, 1536));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS67S0010000_36 aLambdaS67S0010000_36) throws Throwable {
        C1853290yDc c1853290yDc = C1853290yDc.LIZ;
        boolean z = aLambdaS67S0010000_36.z0;
        ArrayList arrayList = new ArrayList();
        C1853310yDe.LIZIZ(arrayList, C1853290yDc.LIZJ, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sortAndInsertSessionWithTimeDesc, unreadSessionMap, finalList = ");
        sb.append(arrayList.size());
        IMLog.i(StringBuilderCache.release(sb));
        if (arrayList.size() < 20) {
            C1853310yDe.LIZIZ(arrayList, C1853290yDc.LIZLLL, true);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sortAndInsertSessionWithTimeDesc, recentlySessionMap, finalList = ");
            sb2.append(arrayList.size());
            IMLog.i(StringBuilderCache.release(sb2));
            if (arrayList.size() < 20) {
                if (z) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - C1853310yDe.LIZ > 60000) {
                        C1853310yDe.LIZ = jCurrentTimeMillis;
                        IMLog.i("msg_split requestOnlineSession");
                        Single.fromObservable(C1750490vXo.LIZ.getRecommendUserFriend(null, "im_friend_tab", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(ImThreadManager.LIZLLL()).subscribe(new SingleObserver<RecommendUserResponse>() { // from class: X.0yC1
                            @Override // io.reactivex.SingleObserver
                            public final void onError(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSuccess(RecommendUserResponse recommendUserResponse) {
                                Integer numValueOf;
                                RecommendUserResponse response = recommendUserResponse;
                                Intrinsics.checkNotNullParameter(response, "response");
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("msg_split requestOnlineSession, response = ");
                                List<RecommendFriendsInfo> friends = response.getFriends();
                                if (friends != null) {
                                    numValueOf = Integer.valueOf(friends.size());
                                } else {
                                    numValueOf = null;
                                }
                                sb3.append(numValueOf);
                                IMLog.i(StringBuilderCache.release(sb3));
                                NoticeSessionUtilsKt.LIZJ("FamiliarTopDataManager_onSuccess", new ALambdaS867S0100000_36(response, 721), true);
                            }
                        });
                        C1848800y6N.LLF("assemble_list", true);
                    }
                }
                C1853310yDe.LIZ(C1853290yDc.LJ, arrayList);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("insertSession, onlineSessionList, finalList = ");
                sb3.append(arrayList.size());
                IMLog.i(StringBuilderCache.release(sb3));
                if (arrayList.size() < 20) {
                    C1853310yDe.LIZ(C1853290yDc.LIZIZ(z), arrayList);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("insertSession, queryFollowedSession, finalList = ");
                    sb4.append(arrayList.size());
                    IMLog.i(StringBuilderCache.release(sb4));
                }
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("msg_split refreshUI, finalList = ");
        sb5.append(arrayList.size());
        IMLog.i(StringBuilderCache.release(sb5));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1853330yDg c1853330yDg = (C1853330yDg) it.next();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("msg_split refreshUI, title = ");
            sb6.append(c1853330yDg.LJ);
            sb6.append(", active = ");
            sb6.append(c1853330yDg.LJII);
            sb6.append(", uid = ");
            sb6.append(c1853330yDg.LIZIZ);
            sb6.append(", unread = ");
            sb6.append(c1853330yDg.LJI);
            sb6.append(", sortOrder = ");
            sb6.append(c1853330yDg.LJIIIIZZ);
            IMLog.LIZ(StringBuilderCache.release(sb6));
        }
        NoticeSessionUtilsKt.runOnMain(C1853290yDc.LIZ, new ALambdaS844S0100000_13(arrayList, (List<C1853330yDg>) 571));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S0010000_36(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
