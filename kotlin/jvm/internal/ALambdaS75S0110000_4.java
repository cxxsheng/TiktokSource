package kotlin.jvm.internal;

import X.C10R9;
import X.C2317371Fga;
import X.C2388009Hf;
import X.C2398509Lg;
import X.C2398909Lk;
import X.InterfaceC2384509Fw;
import X.InterfaceC2398009Lb;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.AppointmentPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.lvideo.filter.PageStatus;
import com.ss.android.ugc.aweme.lvideo.filter.ResultType;
import com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel;
import com.ss.android.ugc.aweme.profile.ui.header.ProfileSignatureView;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public class ALambdaS75S0110000_4 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0110000_4(boolean z, Context context, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0110000_4(boolean z, View view, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = view;
    }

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
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS75S0110000_4 aLambdaS75S0110000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AvAlbumMobUtilsKt.LIZ(creativeMobEvent, (AvAlbumModel) aLambdaS75S0110000_4.l0);
        creativeMobEvent.appendParam("high_light_result", Boolean.valueOf(aLambdaS75S0110000_4.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS75S0110000_4 aLambdaS75S0110000_4, Object obj) {
        Throwable th = (Throwable) obj;
        Function2 function2 = (Function2) aLambdaS75S0110000_4.l0;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(aLambdaS75S0110000_4.z1), new Exception(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS75S0110000_4 aLambdaS75S0110000_4, Object obj) {
        Throwable th = (Throwable) obj;
        Function2 function2 = (Function2) aLambdaS75S0110000_4.l0;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(aLambdaS75S0110000_4.z1), new Exception(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS75S0110000_4 aLambdaS75S0110000_4, Object obj) {
        ProfileSignatureView profileSignatureView;
        C10R9 c10r9;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS75S0110000_4.z1 && (c10r9 = (profileSignatureView = (ProfileSignatureView) aLambdaS75S0110000_4.l0).f) != null) {
            c10r9.LIZLLL(profileSignatureView);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS75S0110000_4 aLambdaS75S0110000_4, Object obj) {
        View view;
        Integer num = (Integer) obj;
        if (aLambdaS75S0110000_4.z1 && num != null && num.intValue() == 5 && (view = (View) aLambdaS75S0110000_4.l0) != null) {
            view.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS75S0110000_4 aLambdaS75S0110000_4, Object obj) {
        Throwable th = (Throwable) obj;
        Function2 function2 = (Function2) aLambdaS75S0110000_4.l0;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(aLambdaS75S0110000_4.z1), new Exception(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS75S0110000_4 aLambdaS75S0110000_4, Object obj) {
        AwemeDraft it = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS75S0110000_4.z1 && !C2317371Fga.LJIJI.isTeenModeOn()) {
            Activity activity = (Activity) aLambdaS75S0110000_4.l0;
            CreativeStyleToastFactory.LIZJ(activity, activity.getString(R.string.__res_0x7f117741));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS75S0110000_4 aLambdaS75S0110000_4, Object obj) {
        String string;
        Boolean bool = (Boolean) obj;
        if (!aLambdaS75S0110000_4.z1) {
            Context context = (Context) aLambdaS75S0110000_4.l0;
            if (!bool.booleanValue()) {
                string = ((Context) aLambdaS75S0110000_4.l0).getString(R.string.__res_0x7f112d29);
            } else {
                string = ((Context) aLambdaS75S0110000_4.l0).getString(R.string.__res_0x7f112d2a);
            }
            DmtToast.makeNeutralToast(context, string).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS75S0110000_4 aLambdaS75S0110000_4, Object obj) {
        if (aLambdaS75S0110000_4.z1) {
            UIUtils.displayToast(((FeedMusicPlaylistDetailFragment) aLambdaS75S0110000_4.l0).getContext(), AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f115737));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS75S0110000_4 aLambdaS75S0110000_4, Object obj) {
        String str;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        AppointmentPresenter appointmentPresenter = (AppointmentPresenter) aLambdaS75S0110000_4.l0;
        InterfaceC2384509Fw interfaceC2384509Fw = appointmentPresenter.v;
        LandscapeFeedItem landscapeFeedItem = appointmentPresenter.x;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct.albumId) == null) {
            str = "";
        }
        interfaceC2384509Fw.LIZ(str, new ALambdaS15S0010000_4(aLambdaS75S0110000_4.z1, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS75S0110000_4 aLambdaS75S0110000_4, Object obj) {
        ResultType resultType;
        C2398909Lk setState = (C2398909Lk) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        PageStatus pageStatus = PageStatus.SUCCESS;
        if (aLambdaS75S0110000_4.z1) {
            resultType = ResultType.LOAD_MORE;
        } else {
            resultType = ResultType.REFRESH;
        }
        return C2398909Lk.LIZ(setState, pageStatus, null, new C2398509Lg(resultType, (List) aLambdaS75S0110000_4.l0), 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS75S0110000_4 aLambdaS75S0110000_4, Object obj) {
        int i;
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (aLambdaS75S0110000_4.z1) {
            i = 2;
        } else {
            i = 1;
        }
        C2388009Hf.LJ("lvideo_filter_load_result", null, jCurrentTimeMillis, i, new JSONObject());
        if (!aLambdaS75S0110000_4.z1) {
            ((TheaterFilterViewModel) aLambdaS75S0110000_4.l0).setState(AFLambdaS356S0000000_4.get$arr$(427));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS75S0110000_4 aLambdaS75S0110000_4, Object obj) {
        String str;
        String strRelease;
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!aLambdaS75S0110000_4.z1) {
            str = "预约";
        } else {
            str = "取消";
        }
        if (NetworkUtils.isNetworkAvailable((Context) aLambdaS75S0110000_4.l0)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("失败");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "网络异常";
        }
        Context context = (Context) aLambdaS75S0110000_4.l0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(",请重试");
        DuxToast.showText(context, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0110000_4(AvAlbumModel avAlbumModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = avAlbumModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS75S0110000_4(Function2 function2, Function2<? super Boolean, ? super Exception, Unit> function22, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = function2;
        this.z1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0110000_4(AppointmentPresenter appointmentPresenter, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = appointmentPresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0110000_4(boolean z, ProfileSignatureView profileSignatureView, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = profileSignatureView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS75S0110000_4(boolean z, boolean z2, List<InterfaceC2398009Lb> list) {
        super(1);
        this.$t = list;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0110000_4(boolean z, FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = feedMusicPlaylistDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0110000_4(boolean z, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0110000_4(boolean z, TheaterFilterViewModel theaterFilterViewModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = theaterFilterViewModel;
    }
}
