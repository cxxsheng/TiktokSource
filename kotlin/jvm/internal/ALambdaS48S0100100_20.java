package kotlin.jvm.internal;

import X.C0XF8;
import X.C1139710feg;
import X.C1141860fi9;
import X.C19252810Dr;
import X.C19270310Kk;
import X.C20957082u;
import X.C2261661DXl;
import X.C382470EsM;
import X.C824140WEn;
import X.InterfaceC829820Wa9;
import Y.AConsumerS107S0100000_20;
import android.os.SystemClock;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivityNewStyle;
import com.ss.android.ugc.aweme.profile.adapter.CollectionTabFolderCoverViewHolder;
import com.ss.android.ugc.aweme.sidebar.business.activity.ActivitySideBarEntryComponent;
import com.ss.android.ugc.aweme.sidebar.component.DefaultSideBarEntryComponent;
import com.ss.android.ugc.aweme.vibrator.ITaskPageVibratorService;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public class ALambdaS48S0100100_20 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS48S0100100_20 aLambdaS48S0100100_20, Object obj) {
        InterfaceC829820Wa9 interfaceC829820Wa9LIZLLL = ((ActivitySideBarEntryComponent) aLambdaS48S0100100_20.l0).LIZLLL();
        if (interfaceC829820Wa9LIZLLL != null) {
            interfaceC829820Wa9LIZLLL.LJJJJI(new C0XF8(aLambdaS48S0100100_20.j1, false), ((ActivitySideBarEntryComponent) aLambdaS48S0100100_20.l0).a.LIZIZ, "show_outer_dot");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS48S0100100_20 aLambdaS48S0100100_20, Object obj) {
        InterfaceC829820Wa9 interfaceC829820Wa9LIZLLL = ((DefaultSideBarEntryComponent) aLambdaS48S0100100_20.l0).LIZLLL();
        if (interfaceC829820Wa9LIZLLL != null) {
            interfaceC829820Wa9LIZLLL.LJJJJI(new C0XF8(aLambdaS48S0100100_20.j1, false), ((DefaultSideBarEntryComponent) aLambdaS48S0100100_20.l0).a.LIZIZ, "show_outer_dot");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS48S0100100_20 aLambdaS48S0100100_20, Object obj) {
        Throwable th = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS48S0100100_20.j1;
        ((RedPacketActivityNewStyle) aLambdaS48S0100100_20.l0).c = 2;
        if (((RedPacketActivityNewStyle) aLambdaS48S0100100_20.l0).h) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(UGFileUtilsKt.getContext(), "加载失败，请检查网络设置后重试", 1));
        }
        ((RedPacketActivityNewStyle) aLambdaS48S0100100_20.l0).j4();
        ((RedPacketActivityNewStyle) aLambdaS48S0100100_20.l0).d4();
        String str = (String) ((RedPacketActivityNewStyle) aLambdaS48S0100100_20.l0).d.getValue();
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        C1141860fi9.LJ(str, "receive_red_packet_page", false, jCurrentTimeMillis, -1, message, null, 64);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS48S0100100_20 aLambdaS48S0100100_20, Object obj) {
        String strLIZIZ;
        List<Aweme> items;
        Aweme aweme;
        Video video;
        UrlModel cover;
        List<String> urlList;
        FeedItemList feedItemList = (FeedItemList) obj;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS48S0100100_20.j1;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", "collect_tab_entrance");
        eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("col_folder_request_quality", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.adapter.CollectionTabFolderCoverViewHolder", "com.ss.android.ugc.aweme.profile.adapter.CollectionTabFolderCoverViewHolder$refreshViewHolder$1$ignoreDisp$1", "invoke", "(Lcom/ss/android/ugc/aweme/feed/model/FeedItemList;)V", "0");
        CollectionTabFolderCoverViewHolder collectionTabFolderCoverViewHolder = (CollectionTabFolderCoverViewHolder) aLambdaS48S0100100_20.l0;
        if (feedItemList == null || (items = feedItemList.getItems()) == null || (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items)) == null || (video = aweme.getVideo()) == null || (cover = video.getCover()) == null || (urlList = cover.getUrlList()) == null || (strLIZIZ = C382470EsM.LIZIZ(urlList)) == null) {
            strLIZIZ = "";
        }
        collectionTabFolderCoverViewHolder.i2(strLIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS48S0100100_20 aLambdaS48S0100100_20, Object obj) {
        FavoritesFolderInfo favoritesFolderInfo;
        Long id;
        C2261661DXl c2261661DXl;
        C19252810Dr c19252810Dr = (C19252810Dr) obj;
        ((CollectionTabFolderCoverViewHolder) aLambdaS48S0100100_20.l0).e = c19252810Dr.LJI();
        CollectionTabFolderCoverViewHolder collectionTabFolderCoverViewHolder = (CollectionTabFolderCoverViewHolder) aLambdaS48S0100100_20.l0;
        if (collectionTabFolderCoverViewHolder.e == 0) {
            if (collectionTabFolderCoverViewHolder.i) {
                RecyclerView.Adapter<?> adapter = collectionTabFolderCoverViewHolder.h;
                if ((adapter instanceof C2261661DXl) && (c2261661DXl = (C2261661DXl) adapter) != null) {
                    c2261661DXl.Q = false;
                    c2261661DXl.V = true;
                    c2261661DXl.notifyDataSetChanged();
                }
            } else {
                ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(collectionTabFolderCoverViewHolder, 595);
                if (collectionTabFolderCoverViewHolder.e != collectionTabFolderCoverViewHolder.f) {
                    aLambdaS851S0100000_20.invoke();
                    collectionTabFolderCoverViewHolder.f = collectionTabFolderCoverViewHolder.e;
                }
                ((CollectionTabFolderCoverViewHolder) aLambdaS48S0100100_20.l0).i2("");
                C20957082u.LIZ();
            }
        } else {
            ALambdaS851S0100000_20 aLambdaS851S0100000_202 = new ALambdaS851S0100000_20(collectionTabFolderCoverViewHolder, 596);
            if (collectionTabFolderCoverViewHolder.e != collectionTabFolderCoverViewHolder.f) {
                aLambdaS851S0100000_202.invoke();
                collectionTabFolderCoverViewHolder.f = collectionTabFolderCoverViewHolder.e;
            }
            List<FavoritesFolderInfo> listLJFF = c19252810Dr.LJFF();
            if (listLJFF != null && (favoritesFolderInfo = (FavoritesFolderInfo) CollectionsKt___CollectionsKt.first((List) listLJFF)) != null && (id = favoritesFolderInfo.getId()) != null) {
                C19270310Kk.LIZIZ.LJFF(1, id.longValue(), 0L).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS48S0100100_20(aLambdaS48S0100100_20.j1, (CollectionTabFolderCoverViewHolder) aLambdaS48S0100100_20.l0, 2), 48), new AConsumerS107S0100000_20(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.profile.adapter.CollectionTabFolderCoverViewHolder$refreshViewHolder$1$ignoreDisp$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getFavoritesVideoListInFolder error: ");
                        sb.append(th);
                        CrashlyticsWrapper.log(6, "", StringBuilderCache.release(sb));
                        return Unit.INSTANCE;
                    }
                }, 48));
            } else {
                ((CollectionTabFolderCoverViewHolder) aLambdaS48S0100100_20.l0).i2("");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS48S0100100_20 aLambdaS48S0100100_20, Object obj) {
        int iValueOf;
        C1139710feg c1139710feg = (C1139710feg) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS48S0100100_20.j1;
        C824140WEn c824140WEn = (C824140WEn) c1139710feg.LIZ();
        if (c824140WEn != null) {
            RedPacketActivityNewStyle redPacketActivityNewStyle = (RedPacketActivityNewStyle) aLambdaS48S0100100_20.l0;
            int i = 1;
            if (c1139710feg.LIZLLL()) {
                redPacketActivityNewStyle.j = c824140WEn;
                if (c824140WEn.LJIILIIL() == 0) {
                    iValueOf = 3;
                } else {
                    if (c824140WEn.LIZIZ() <= 0) {
                        i = 0;
                    }
                    iValueOf = Integer.valueOf(i);
                }
                redPacketActivityNewStyle.c = iValueOf;
                redPacketActivityNewStyle.j4();
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("receive_red_packet_show", redPacketActivityNewStyle.a4(), "com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivityNewStyle", "com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivityNewStyle", "doOnReceiveRedPacketShowEvent", "()V", "0");
                ((ITaskPageVibratorService) redPacketActivityNewStyle.f10320m.getValue()).tryPlayContinuousWithDuration("login_success", c824140WEn.LJIILLIIL());
                C1141860fi9.LJ((String) redPacketActivityNewStyle.d.getValue(), "receive_red_packet_page", true, jCurrentTimeMillis, 0, null, (C824140WEn) c1139710feg.LIZ(), 48);
            } else {
                C824140WEn c824140WEn2 = redPacketActivityNewStyle.j;
                if (c824140WEn2 == null || c824140WEn2.LJIILIIL() != 1) {
                    redPacketActivityNewStyle._$_findCachedViewById(R.id.e5a).setVisibility(8);
                    redPacketActivityNewStyle._$_findCachedViewById(R.id.e4l).setVisibility(8);
                    redPacketActivityNewStyle._$_findCachedViewById(R.id.e43).setVisibility(8);
                    redPacketActivityNewStyle._$_findCachedViewById(R.id.r_u_res_0x7f0a78e8).setVisibility(8);
                    redPacketActivityNewStyle._$_findCachedViewById(R.id.hvm).setVisibility(0);
                    redPacketActivityNewStyle._$_findCachedViewById(R.id.vr7).setVisibility(0);
                    redPacketActivityNewStyle._$_findCachedViewById(R.id.vss).setVisibility(0);
                    redPacketActivityNewStyle._$_findCachedViewById(R.id.vsr).setVisibility(8);
                    ((TextView) redPacketActivityNewStyle._$_findCachedViewById(R.id.vst)).setText(redPacketActivityNewStyle.getString(R.string.__res_0x7f113733));
                    redPacketActivityNewStyle._$_findCachedViewById(R.id._2ah_res_0x7f0ab81e).setVisibility(0);
                    redPacketActivityNewStyle.X3();
                }
                String str = (String) redPacketActivityNewStyle.d.getValue();
                int errorCode = c1139710feg.getErrorCode();
                String errorMsg = c1139710feg.getErrorMsg();
                if (errorMsg == null) {
                    errorMsg = "";
                }
                C1141860fi9.LJ(str, "receive_red_packet_page", false, jCurrentTimeMillis, errorCode, errorMsg, null, 64);
            }
        }
        ((RedPacketActivityNewStyle) aLambdaS48S0100100_20.l0).d4();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0100100_20(ActivitySideBarEntryComponent activitySideBarEntryComponent, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = activitySideBarEntryComponent;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0100100_20(CollectionTabFolderCoverViewHolder collectionTabFolderCoverViewHolder, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = collectionTabFolderCoverViewHolder;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0100100_20(DefaultSideBarEntryComponent defaultSideBarEntryComponent, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = defaultSideBarEntryComponent;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0100100_20(long j, RedPacketActivityNewStyle redPacketActivityNewStyle, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = redPacketActivityNewStyle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0100100_20(long j, CollectionTabFolderCoverViewHolder collectionTabFolderCoverViewHolder, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = collectionTabFolderCoverViewHolder;
    }
}
