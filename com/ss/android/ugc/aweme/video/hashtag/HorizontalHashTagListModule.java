package com.ss.android.ugc.aweme.video.hashtag;

import X.C0TYL;
import X.C0U4F;
import X.C0U4L;
import X.C746810TBc;
import X.C755570Tdg;
import X.C757540Tgr;
import X.C769960U2d;
import X.C770060U2n;
import X.InterfaceC746820TBd;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagHideRecommendExperiment;
import com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.video.hashtag.helper.HashTagDataHandler;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class HorizontalHashTagListModule extends FakeHorizontalHashTagListModule {
    public final Lazy LJII;
    public final RecommendHashTagListGuideLayout LJIIIIZZ;
    public final Lazy LJIIIZ;
    public AVRecommendHashTagResponse LJIIJ;
    public Drawable LJIIJJI;
    public ObjectAnimator LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public String LJIILL;

    @Override // X.C770050U2m
    public final String LIZ() {
        String str = this.LJIILL;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void LJI() {
        RecyclerView recyclerView;
        if (LIZLLL().getItemCount() <= 2 && (recyclerView = this.LIZLLL) != null) {
            recyclerView.setVisibility(8);
        }
    }

    public final void LJFF() {
        ObjectAnimator objectAnimator = this.LJIIL;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) this.LJII.getValue();
        if (appCompatTextView != null) {
            appCompatTextView.setCompoundDrawablePadding(((Number) this.LJIILIIL.getValue()).intValue());
            appCompatTextView.setCompoundDrawables(this.LJIIJJI, null, null, null);
        }
        this.LJIIL = null;
    }

    @Override // X.C770050U2m
    public final void LIZJ(boolean z) {
        String str = "tag_list_fold";
        EditReportModel editReportModel = null;
        int i = 8;
        if (HashTagCountLimitLevelExperiment.LIZLLL()) {
            RecyclerView recyclerView = this.LIZLLL;
            if (recyclerView != null && recyclerView.getVisibility() == 0) {
                RecyclerView recyclerView2 = this.LIZLLL;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(8);
                }
                VideoPublishEditModel videoPublishEditModel = this.LIZ.LJ;
                if (videoPublishEditModel != null) {
                    editReportModel = videoPublishEditModel.getEditReportModel();
                }
                HashTagCountLimitLevelExperiment.LJ("tag_list_fold", editReportModel, this.LIZ.LIZJ);
                return;
            }
            return;
        }
        RecyclerView recyclerView3 = this.LIZLLL;
        if (recyclerView3 != null) {
            if (z) {
                i = 0;
            }
            recyclerView3.setVisibility(i);
        }
        if (HashTagCountLimitLevelExperiment.LIZ() != 2) {
            return;
        }
        RecyclerView recyclerView4 = this.LIZLLL;
        if (recyclerView4 != null && recyclerView4.getVisibility() == 0) {
            str = "tag_list_expand";
        }
        VideoPublishEditModel videoPublishEditModel2 = this.LIZ.LJ;
        if (videoPublishEditModel2 != null) {
            editReportModel = videoPublishEditModel2.getEditReportModel();
        }
        HashTagCountLimitLevelExperiment.LJ(str, editReportModel, this.LIZ.LIZJ);
    }

    @Override // com.ss.android.ugc.aweme.video.hashtag.FakeHorizontalHashTagListModule
    public final void LJ(AVChallenge challenge) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        C769960U2d c769960U2d = (C769960U2d) this.LIZ.LIZIZ;
        c769960U2d.k = false;
        HashTagMentionEditText hashTagMentionEditText = c769960U2d.g.LIZIZ;
        int selectionStart = hashTagMentionEditText.getSelectionStart();
        C757540Tgr c757540TgrLIZ = C0TYL.LIZ(hashTagMentionEditText.getText().toString().substring(0, selectionStart), challenge.getChallengeName());
        hashTagMentionEditText.getText().replace(selectionStart, selectionStart, c757540TgrLIZ.LIZJ);
        InterfaceC746820TBd interfaceC746820TBd = c769960U2d.z;
        if (interfaceC746820TBd != null) {
            ((C746810TBc) interfaceC746820TBd).LIZ(challenge, false);
        }
        hashTagMentionEditText.LJIIZILJ(true);
        hashTagMentionEditText.LIZJ(challenge, c757540TgrLIZ.LIZJ.trim());
        c769960U2d.LIZJ(hashTagMentionEditText);
        C755570Tdg.LIZ(challenge, true);
        RecommendHashTagListGuideLayout recommendHashTagListGuideLayout = this.LJIIIIZZ;
        if (recommendHashTagListGuideLayout != null) {
            recommendHashTagListGuideLayout.LIZ();
        }
        LJI();
        if (((Boolean) HashTagHideRecommendExperiment.LIZ.getValue()).booleanValue() && (recyclerView = this.LIZLLL) != null) {
            recyclerView.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalHashTagListModule(C770060U2n constructorParam) {
        int iIntValue;
        super(constructorParam);
        Intrinsics.checkNotNullParameter(constructorParam, "constructorParam");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
        this.LJII = lazy;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 883));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(699));
        this.LJIILIIL = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(698));
        this.LJIILJJIL = lazy3;
        Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f0827ea);
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = R.drawable.__res_0x7f0833fd;
        }
        Drawable drawable = ContextCompat.getDrawable(this.LIZ.LIZ.getContext(), iIntValue);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        } else {
            drawable = null;
        }
        this.LJIIJJI = drawable;
        Drawable drawable2 = ContextCompat.getDrawable(this.LIZ.LIZ.getContext(), R.drawable.__res_0x7f0827e7);
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth() - ((Number) lazy3.getValue()).intValue(), drawable2.getIntrinsicHeight() - ((Number) lazy3.getValue()).intValue());
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(drawable2, "level", 0, 10000);
            if (objectAnimatorOfInt != null) {
                objectAnimatorOfInt.setDuration(800L);
                objectAnimatorOfInt.setRepeatCount(-1);
                objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
            } else {
                objectAnimatorOfInt = null;
            }
            this.LJIIL = objectAnimatorOfInt;
        } else {
            drawable2 = null;
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) lazy.getValue();
        if (appCompatTextView != null) {
            appCompatTextView.setCompoundDrawablePadding(((Number) lazy2.getValue()).intValue() + ((Number) lazy3.getValue()).intValue());
            appCompatTextView.setCompoundDrawables(drawable2, null, null, null);
        }
        ObjectAnimator objectAnimator = this.LJIIL;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.LIZ, R.id.vlo);
        RecommendHashTagListGuideLayout recommendHashTagListGuideLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RecommendHashTagListGuideLayout ? (RecommendHashTagListGuideLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById : null;
        this.LJIIIIZZ = recommendHashTagListGuideLayout;
        if (recommendHashTagListGuideLayout != null) {
            recommendHashTagListGuideLayout.setCreationId(this.LIZ.LIZJ);
        }
    }

    @Override // X.C770050U2m
    public final void LIZIZ(AVRecommendHashTagResponse aVRecommendHashTagResponse) {
        ArrayList arrayList;
        HashTagMobHelper hashTagMobHelper;
        if (this.LJIIJ == null) {
            AVRecommendHashTagResponse aVRecommendHashTagResponse2 = new AVRecommendHashTagResponse();
            List<C0U4L> listLIZ = aVRecommendHashTagResponse.LIZ();
            int i = 0;
            if (listLIZ != null) {
                arrayList = new ArrayList();
                for (Object obj : listLIZ) {
                    if (((C0U4L) obj).LIZ != 2) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            aVRecommendHashTagResponse2.LJI(arrayList);
            aVRecommendHashTagResponse2.LJIIJ(aVRecommendHashTagResponse.LJ());
            aVRecommendHashTagResponse2.LJIIJJI(aVRecommendHashTagResponse.LJFF());
            aVRecommendHashTagResponse2.LJIIIZ(aVRecommendHashTagResponse.LIZLLL());
            aVRecommendHashTagResponse2.LJII(aVRecommendHashTagResponse.LIZIZ());
            aVRecommendHashTagResponse2.LJIIIIZZ(aVRecommendHashTagResponse.LIZJ());
            this.LJIIJ = aVRecommendHashTagResponse2;
            List<C0U4L> listLIZ2 = aVRecommendHashTagResponse2.LIZ();
            if (listLIZ2 != null && !listLIZ2.isEmpty()) {
                if (this.LJIIJ != null) {
                    LJFF();
                }
                ArrayList arrayList2 = new ArrayList();
                HashTagCountLimitLevelExperiment.LIZLLL();
                List<C0U4F> listLIZIZ = HashTagDataHandler.LIZIZ(this.LJIIJ);
                if (((LinkedList) listLIZIZ).size() > 20) {
                    listLIZIZ = listLIZIZ.subList(0, 20);
                }
                arrayList2.addAll(listLIZIZ);
                LIZLLL().setData(arrayList2);
                LIZLLL().notifyDataSetChanged();
                if (LIZLLL().getItemCount() > 2 && (hashTagMobHelper = (HashTagMobHelper) this.LJIIIZ.getValue()) != null) {
                    hashTagMobHelper.dl1();
                }
                ArrayList arrayList3 = new ArrayList(LIZLLL().f3277m);
                if (this.LJIILL == null) {
                    StringBuilder sb = new StringBuilder();
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        sb.append(((C0U4F) next).LIZ.getChallengeName());
                        if (i < arrayList3.size() - 1) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        i = i2;
                    }
                    this.LJIILL = sb.toString();
                }
                LJI();
                RecyclerView recyclerView = this.LIZLLL;
                if (recyclerView != null) {
                    recyclerView.getVisibility();
                    return;
                }
                return;
            }
            LJFF();
            LJI();
        }
    }
}
