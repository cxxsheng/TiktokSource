package kotlin.jvm.internal;

import X.C100K;
import X.C10GB;
import X.C10RI;
import X.C1258404pP;
import X.C19244810Ap;
import X.C19244910Aq;
import X.C19252810Dr;
import X.C19262210Hh;
import X.C19262310Hi;
import X.C2018807ol;
import X.C817760Vvn;
import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.event.FavoriteFolderRefreshEvent;
import com.ss.android.ugc.aweme.favorites.ui.video.ActionsOnFavoritesVideos;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.pad_impl.channel.game.wrapper.SectionViewHolderWrapperOpt;
import com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel;
import com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeListModuleV2;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS86S0201000_38 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS86S0201000_38 aLambdaS86S0201000_38, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C19262210Hh) aLambdaS86S0201000_38.l1).g.invoke((FavoritesFolderInfo) aLambdaS86S0201000_38.l0, Integer.valueOf(aLambdaS86S0201000_38.i2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS86S0201000_38 aLambdaS86S0201000_38, Object obj) {
        ((FansNoticeListModuleV2) aLambdaS86S0201000_38.l1).LJIILJJIL(aLambdaS86S0201000_38.i2, (User) aLambdaS86S0201000_38.l0, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS86S0201000_38 aLambdaS86S0201000_38, Object obj) {
        int size;
        String str = (String) obj;
        ChannelDataViewModel channelDataViewModel = ((SectionViewHolderWrapperOpt) aLambdaS86S0201000_38.l1).f;
        if (str == null) {
            str = "";
        }
        int i = aLambdaS86S0201000_38.i2;
        ArrayList<C19244810Ap> arrayListLIZJ = ((C19244910Aq) aLambdaS86S0201000_38.l0).LIZJ();
        if (arrayListLIZJ != null) {
            size = arrayListLIZJ.size();
        } else {
            size = 10;
        }
        channelDataViewModel.cl1(i, str, size, AFLambdaS396S0000000_38.get$arr$(313));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS86S0201000_38 aLambdaS86S0201000_38, Object obj) {
        Long id;
        FavoritesFolderInfo folder = ((FavoritesSubFragmentVideoList) aLambdaS86S0201000_38.l1).Q;
        Intrinsics.checkNotNull(folder);
        long size = ((List) aLambdaS86S0201000_38.l0).size();
        Intrinsics.checkNotNullParameter(folder, "folder");
        boolean z = false;
        TrackerAttributionWrapper.mobClickHelperOnEventV3("remove_favorite_folder", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("folder_name", String.valueOf(folder.getName())), TuplesKt.to("folder_id", String.valueOf(folder.getId())), TuplesKt.to("video_cnt", String.valueOf(size))), "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onRemoveVideoToFavoritesFolder", "(Lcom/ss/android/ugc/aweme/feed/model/FavoritesFolderInfo;J)V", ProfileManager.VERSION);
        FavoritesSubFragmentVideoList favoritesSubFragmentVideoList = (FavoritesSubFragmentVideoList) aLambdaS86S0201000_38.l1;
        FavoritesFolderInfo favoritesFolderInfoLJ = ((C19252810Dr) obj).LJ();
        if (favoritesFolderInfoLJ != null && favoritesFolderInfoLJ.getVideosCount() > 0) {
            z = true;
        }
        favoritesSubFragmentVideoList.rW(z);
        ((FavoritesSubFragmentVideoList) aLambdaS86S0201000_38.l1).tryRefreshList();
        EventBusWrapper.post(new FavoriteFolderRefreshEvent());
        Context context = ((FavoritesSubFragmentVideoList) aLambdaS86S0201000_38.l1).getContext();
        AhaUtil.Companion.getClass();
        DmtToast.makeNeutralToast(context, C817760Vvn.LJFF(R.string.__res_0x7f117c89)).show();
        C2018807ol c2018807olLIZ = C10GB.LIZ((FavoritesSubFragmentVideoList) aLambdaS86S0201000_38.l1);
        if (c2018807olLIZ != null) {
            FavoritesFolderInfo favoritesFolderInfo = ((FavoritesSubFragmentVideoList) aLambdaS86S0201000_38.l1).Q;
            if (favoritesFolderInfo != null) {
                id = favoritesFolderInfo.getId();
            } else {
                id = null;
            }
            c2018807olLIZ.Yk1(id, ActionsOnFavoritesVideos.ACTION_MANAGE_IN_BATCH);
        }
        FavoritesSubFragmentVideoList favoritesSubFragmentVideoList2 = (FavoritesSubFragmentVideoList) aLambdaS86S0201000_38.l1;
        FavoritesFolderInfo favoritesFolderInfo2 = favoritesSubFragmentVideoList2.Q;
        if (favoritesFolderInfo2 != null) {
            favoritesFolderInfo2.setVideosCount(favoritesFolderInfo2.getVideosCount() - aLambdaS86S0201000_38.i2);
            favoritesSubFragmentVideoList2.RV();
        }
        ((FavoritesSubFragmentVideoList) aLambdaS86S0201000_38.l1).onBackPress();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005c A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS86S0201000_38 r7, java.lang.Object r8) {
        /*
            X.104E r8 = (X.C104E) r8
            java.lang.String r0 = "$this$batchOp"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r8.LJI()
            r4 = 1
            r3 = 0
            if (r0 != 0) goto L3d
            r6 = 1
            java.lang.Object r2 = r7.l1
            com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel r2 = (com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel) r2
            X.104P r0 = r2.a
            com.ss.android.ugc.aweme.recuser.config.RecUserModelConfig r0 = r0.LJFF
            X.102G r0 = r0.LJFF
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L2c
            X.100M r1 = new X.100M
            com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository r0 = r2.f
            int r0 = r0.LIZJ()
            r1.<init>(r0)
            r8.LIZ(r1)
        L2c:
            int r5 = r7.i2
            java.lang.Object r2 = r7.l0
            X.100K r2 = (X.C100K) r2
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.Object r1 = r8.LIZ
            monitor-enter(r1)
            if (r5 < 0) goto L5c
            goto L3f
        L3d:
            r6 = 0
            goto L2c
        L3f:
            java.util.List<X.100K> r0 = r8.LIZIZ     // Catch: java.lang.Throwable -> L59
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L59
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L59
            if (r5 > r0) goto L5c
            boolean r0 = r8.LIZIZ(r2)     // Catch: java.lang.Throwable -> L59
            if (r0 != 0) goto L57
            java.util.List<X.100K> r0 = r8.LIZIZ     // Catch: java.lang.Throwable -> L59
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L59
            r0.add(r5, r2)     // Catch: java.lang.Throwable -> L59
            goto L5e
        L57:
            r0 = 0
            goto L5f
        L59:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L5c:
            monitor-exit(r1)
            goto L65
        L5e:
            r0 = 1
        L5f:
            monitor-exit(r1)
            if (r0 == 0) goto L65
            r8.LJ()
        L65:
            if (r6 == 0) goto L77
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel r0 = (com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel) r0
            androidx.lifecycle.MutableLiveData<X.104I> r0 = r0.e
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L7a
            boolean r0 = r0 instanceof X.C104H
            if (r0 != r4) goto L7a
        L77:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7a:
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel r0 = (com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel) r0
            androidx.lifecycle.MutableLiveData<X.104I> r2 = r0.e
            X.104K r1 = new X.104K
            java.util.List r0 = r8.LIZLLL()
            r1.<init>(r4, r0, r3)
            com.ss.android.ugc.aweme.recuser.core.utils.RecUserUtilsKt.LIZ(r2, r1)
            goto L77
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS86S0201000_38.invoke$4(kotlin.jvm.internal.ALambdaS86S0201000_38, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS86S0201000_38 aLambdaS86S0201000_38, Object obj) {
        SmartImageView smartImageView;
        FavoritesFolderInfo operateDataSafely = (FavoritesFolderInfo) obj;
        Intrinsics.checkNotNullParameter(operateDataSafely, "$this$operateDataSafely");
        DuxTextView duxTextView = ((C19262310Hi) aLambdaS86S0201000_38.l0).a;
        String name = operateDataSafely.getName();
        if (name == null) {
            name = "";
        }
        duxTextView.setText(name);
        if (operateDataSafely.isFake()) {
            ((C19262310Hi) aLambdaS86S0201000_38.l0).b.setCircleOptions((CircleOptions) ((C19262210Hh) aLambdaS86S0201000_38.l1).k.getValue());
            SmartImageView smartImageView2 = ((C19262310Hi) aLambdaS86S0201000_38.l0).b;
            int i = C19262210Hh.l;
            smartImageView2.setPadding(i, i, i, i);
            ((C19262310Hi) aLambdaS86S0201000_38.l0).b.setBackground(ResUtilKt.getDrawable(R.drawable.__res_0x7f084f7a));
            C10RI c10ri = C10RI.LIZ;
            SmartImageView smartImageView3 = ((C19262310Hi) aLambdaS86S0201000_38.l0).b;
            Intrinsics.checkNotNullExpressionValue(smartImageView3, "<get-ivCover>(...)");
            C10RI.LJIJI(c10ri, smartImageView3, R.drawable.__res_0x7f082caa);
        } else {
            ((C19262310Hi) aLambdaS86S0201000_38.l0).b.setCircleOptions((CircleOptions) ((C19262210Hh) aLambdaS86S0201000_38.l1).i.getValue());
            ((C19262310Hi) aLambdaS86S0201000_38.l0).b.setColorFilter((ColorFilter) null);
            String strSimpleCoverUrl = operateDataSafely.simpleCoverUrl();
            if (strSimpleCoverUrl != null && (smartImageView = ((C19262310Hi) aLambdaS86S0201000_38.l0).b) != null) {
                smartImageView.display(new LightenImageRequestBuilder(strSimpleCoverUrl).LIZ());
            }
            ((C19262310Hi) aLambdaS86S0201000_38.l0).b.setPadding(0, 0, 0, 0);
        }
        SmartImageView smartImageView4 = ((C19262310Hi) aLambdaS86S0201000_38.l0).c;
        if (smartImageView4 != null) {
            smartImageView4.setVisibility(8);
        }
        if (operateDataSafely.isPrivate() && !operateDataSafely.isFake()) {
            ((C19262310Hi) aLambdaS86S0201000_38.l0).a.setPadding(0, 0, DimensUtilKt.getDp(13), 0);
            AppCompatImageView appCompatImageView = ((C19262310Hi) aLambdaS86S0201000_38.l0).f;
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(0);
            }
        } else {
            ((C19262310Hi) aLambdaS86S0201000_38.l0).a.setPadding(0, DimensUtilKt.getDp(1), 0, 0);
            AppCompatImageView appCompatImageView2 = ((C19262310Hi) aLambdaS86S0201000_38.l0).f;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setVisibility(8);
            }
        }
        DmtTextView dmtTextView = ((C19262310Hi) aLambdaS86S0201000_38.l0).g;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
        if (!operateDataSafely.isPrivate()) {
            ((C19262310Hi) aLambdaS86S0201000_38.l0).g.setText(ResUtilKt.getString(R.string.__res_0x7f116e23));
        } else {
            ((C19262310Hi) aLambdaS86S0201000_38.l0).g.setText(ResUtilKt.getString(R.string.__res_0x7f116dd6));
        }
        C1258404pP.LIZJ(((C19262310Hi) aLambdaS86S0201000_38.l0).itemView, new ALambdaS86S0201000_38((C19262210Hh) aLambdaS86S0201000_38.l1, operateDataSafely, aLambdaS86S0201000_38.i2, 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0201000_38(C19262210Hh c19262210Hh, FavoritesFolderInfo favoritesFolderInfo, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c19262210Hh;
        this.l0 = favoritesFolderInfo;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0201000_38(C19262310Hi c19262310Hi, C19262210Hh c19262210Hh, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c19262310Hi;
        this.l1 = c19262210Hh;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0201000_38(RecUserViewModel recUserViewModel, int i, C100K c100k, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = recUserViewModel;
        this.i2 = i;
        this.l0 = c100k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0201000_38(SectionViewHolderWrapperOpt sectionViewHolderWrapperOpt, int i, C19244910Aq c19244910Aq, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = sectionViewHolderWrapperOpt;
        this.i2 = i;
        this.l0 = c19244910Aq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0201000_38(FansNoticeListModuleV2 fansNoticeListModuleV2, int i, User user, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = fansNoticeListModuleV2;
        this.i2 = i;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS86S0201000_38(FavoritesSubFragmentVideoList favoritesSubFragmentVideoList, FavoritesSubFragmentVideoList favoritesSubFragmentVideoList2, List<String> list, int i) {
        super(1);
        this.$t = i;
        this.l1 = favoritesSubFragmentVideoList;
        this.l0 = favoritesSubFragmentVideoList2;
        this.i2 = list;
    }
}
