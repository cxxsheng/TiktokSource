package com.ss.android.ugc.aweme.mix.recommend.quick.vh.presenter;

import X.C06AR;
import X.C094Z;
import X.C0XWX;
import X.C1694890u68;
import X.C1699130uCy;
import X.C1699630uDm;
import X.C554090LhU;
import X.C818150VwQ;
import X.C846803Cl;
import X.C931503dm;
import Y.ACListenerS40S0100000_2;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStatusStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.mix.ext.MixDescExtensionKt;
import com.ss.android.ugc.aweme.mix.flow.RecommendCompilationFlowV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public final class CompilationRecommendUIPresenter extends C818150VwQ {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 629));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 348));
    public String c = "";

    public final Aweme T() {
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            return videoItemParams.getAweme();
        }
        return null;
    }

    public final C554090LhU U() {
        return (C554090LhU) this.a.getValue();
    }

    public final VideoViewLocation V() {
        int width;
        int height;
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme == null) {
            return null;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(getView(), iArr);
        Video video = aweme.getVideo();
        if (video != null) {
            width = video.getWidth();
        } else {
            width = 0;
        }
        Video video2 = aweme.getVideo();
        if (video2 != null) {
            height = video2.getHeight();
        } else {
            height = 0;
        }
        float height2 = getView().getHeight() / getView().getWidth();
        if (height / width < 1.0f && height2 > 1.0f) {
            return null;
        }
        VideoViewLocation videoViewLocation = new VideoViewLocation();
        videoViewLocation.x = iArr[0];
        videoViewLocation.y = iArr[1];
        videoViewLocation.width = getView().getWidth();
        videoViewLocation.height = getView().getHeight();
        videoViewLocation.aid = aweme.getAid();
        videoViewLocation.oneOff = true;
        VideoViewLocation.aweme = aweme;
        videoViewLocation.token = System.currentTimeMillis();
        return videoViewLocation;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        MutableLiveData<Pair<Boolean, String>> mutableLiveData;
        if (fragment == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.b.observe(fragment, new AObserverS263S0100000_33(this, 144));
        C846803Cl c846803Cl = (C846803Cl) this.b.getValue();
        if (c846803Cl != null && (mutableLiveData = c846803Cl.b) != null) {
            mutableLiveData.observe(fragment, new C931503dm(new ALambdaS474S0200000_1(feedItemFragmentVM, this, 27)));
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        MixStruct mixInfo;
        boolean z;
        String authorUid;
        String uid;
        long j;
        String strLIZ;
        MixStruct mixInfo2;
        String nickname;
        User author;
        C1699630uDm c1699630uDm;
        MixStruct mixStructLIZ;
        User user;
        boolean z2;
        Long lValueOf;
        MixStruct mixInfo3;
        MixStatisStruct mixStatisStruct;
        String str;
        MixStatusStruct mixStatusStruct;
        String string = QPresenterKt.getContext(this).getString(R.string.__res_0x7f115d80, Long.valueOf(C1694890u68.LJI(T())));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Query queryFind = getQuery().find(R.id._1x4_res_0x7f0ab58b);
        queryFind.text(string);
        queryFind.clickListener(new ACListenerS40S0100000_2(this, 3167));
        C094Z.LIZLLL((TextView) getQuery().find(R.id._1x4_res_0x7f0ab58b).viewNullable(), 17.0f, 1.15f, 1.15f);
        Aweme awemeT = T();
        if (awemeT != null) {
            mixInfo = awemeT.getMixInfo();
        } else {
            mixInfo = null;
        }
        if (C1699130uCy.LJIIIZ(mixInfo) && mixInfo != null && (mixStatusStruct = mixInfo.status) != null && mixStatusStruct.isCollected() == 1) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (z) {
            this.c = "favourite_compilation";
            strLIZ = QPresenterKt.getContext(this).getString(R.string.__res_0x7f115d54);
            Intrinsics.checkNotNull(strLIZ);
        } else {
            Aweme awemeT2 = T();
            if (awemeT2 != null) {
                authorUid = awemeT2.getAuthorUid();
            } else {
                authorUid = null;
            }
            RecommendCompilationFlowV2 recommendCompilationFlowV2 = U().a;
            if (recommendCompilationFlowV2 != null && (c1699630uDm = recommendCompilationFlowV2.u) != null && (mixStructLIZ = c1699630uDm.LIZ()) != null && (user = mixStructLIZ.author) != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(authorUid, uid)) {
                Aweme awemeT3 = T();
                if (awemeT3 == null || (author = awemeT3.getAuthor()) == null || (nickname = author.getNickname()) == null) {
                    nickname = "";
                }
                this.c = "same_author";
                if (ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn()) {
                    strLIZ = QPresenterKt.getContext(this).getString(R.string.__res_0x7f115d7d, nickname);
                    Intrinsics.checkNotNull(strLIZ);
                } else {
                    strLIZ = QPresenterKt.getContext(this).getString(R.string.__res_0x7f115d21, nickname);
                    Intrinsics.checkNotNull(strLIZ);
                }
            } else {
                Aweme awemeT4 = T();
                if (awemeT4 != null && (mixInfo2 = awemeT4.getMixInfo()) != null) {
                    j = mixInfo2.updateTime;
                } else {
                    j = 0;
                }
                strLIZ = C0XWX.LIZ(j);
                if (StringUtilsKt.isNonNullOrEmpty(strLIZ)) {
                    this.c = "update_time";
                } else {
                    this.c = "";
                }
            }
        }
        if (strLIZ.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            getQuery().find(R.id.yy6).gone();
        } else {
            Query queryFind2 = getQuery().find(R.id.yy6);
            queryFind2.text(strLIZ);
            queryFind2.visible();
        }
        C094Z.LIZIZ(getQuery().find(R.id.et7).viewNullable(), 24, 24, 1.15f, 1.3f);
        Query queryFind3 = getQuery().find(R.id.et9);
        Aweme awemeT5 = T();
        if (awemeT5 != null) {
            MixStruct mixInfo4 = awemeT5.getMixInfo();
            if (mixInfo4 != null && (str = mixInfo4.mixName) != null) {
                str2 = str;
            }
        } else {
            str2 = null;
        }
        queryFind3.text(str2);
        C094Z.LIZLLL((TextView) getQuery().find(R.id.et9).viewNullable(), 17.0f, 1.15f, 1.3f);
        Aweme awemeT6 = T();
        if (awemeT6 != null && (mixInfo3 = awemeT6.getMixInfo()) != null && (mixStatisStruct = mixInfo3.statis) != null) {
            lValueOf = Long.valueOf(mixStatisStruct.collectVV);
        } else {
            lValueOf = null;
        }
        if (lValueOf != null && lValueOf.longValue() > 0) {
            Context context = QPresenterKt.getContext(this);
            Object[] objArr = new Object[1];
            lValueOf.longValue();
            String strLIZ2 = C06AR.LIZ(lValueOf.longValue());
            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ2, (CharSequence) "w", false, 2, (Object) null)) {
                strLIZ2 = StringsKt__StringsJVMKt.replace$default(strLIZ2, "w", "万", false, 4, (Object) null);
            }
            objArr[0] = strLIZ2;
            String string2 = context.getString(R.string.__res_0x7f115d7a, objArr);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            Query queryFind4 = getQuery().find(R.id.eut);
            queryFind4.text(string2);
            queryFind4.visible();
            C094Z.LIZLLL((TextView) getQuery().find(R.id.eut).viewNullable(), 15.0f, 1.15f, 1.3f);
        } else {
            getQuery().find(R.id.eut).gone();
        }
        getQuery().find(R.id.l2w).clickListener(new ACListenerS40S0100000_2(this, 3168));
        Query queryFind5 = getQuery().find(R.id.tv_desc);
        queryFind5.text(MixDescExtensionKt.LIZJ(T()));
        TextView textView = (TextView) queryFind5.viewNullable();
        C094Z.LIZLLL(textView, 15.0f, 1.15f, 1.3f);
        MixDescExtensionKt.LIZ(T(), textView, false);
        getQuery().find(R.id.i5n).clickListener(new ACListenerS40S0100000_2(this, 3166));
    }
}
