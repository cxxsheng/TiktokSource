package com.ss.android.ugc.aweme.questionnaire;

import X.C1677140tdV;
import X.C1677340tdp;
import X.InterfaceC1653600t1X;
import X.InterfaceC1659530tB6;
import X.InterfaceC1677110tdS;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.questionnaire.QuestionnaireState;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.QuestionnaireStruct;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class SimpleQuestionBulletHolderProviderFactory implements IBulletHolderProviderFactory {
    public static SimpleQuestionBulletHolderProviderFactory LJIILLIIL() {
        return new SimpleQuestionBulletHolderProviderFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Map LIZIZ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final int LIZJ(Aweme aweme) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJII() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final HunterCachePool LJIIIZ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Map LJIIJ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LJIIL(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Bundle LJIILL(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final int getAwemeType() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void getScene() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final C1677340tdp LIZ() {
        return C1677340tdp.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final InterfaceC1677110tdS LJIILIIL() {
        return new InterfaceC1677110tdS() { // from class: X.0tdW
            @Override // X.InterfaceC1677110tdS
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1677110tdS
            public final String LIZIZ(Context context) {
                return "";
            }

            @Override // X.InterfaceC1677110tdS
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1677110tdS
            public final String LIZLLL(Context context) {
                return "";
            }

            @Override // X.InterfaceC1677110tdS
            public final void LJ(int i, int i2, int i3, String str, String str2) {
            }

            @Override // X.InterfaceC1677110tdS
            public final String LJFF(Context context) {
                return "";
            }

            @Override // X.InterfaceC1677110tdS
            public final void LJI() {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final InterfaceC1653600t1X getCallback() {
        return new InterfaceC1653600t1X() { // from class: X.0tVy
            public Aweme a;
            public Context b;
            public final JSONObject c = new JSONObject();
            public final JSONObject d = new JSONObject();
            public boolean e;

            @Override // X.InterfaceC1653600t1X
            public final void unBind() {
                this.a = null;
            }

            @Override // X.InterfaceC1653600t1X
            public final void LIZIZ(InterfaceC1659530tB6 context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LIZJ(InterfaceC1659530tB6 context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LJFF(InterfaceC1659530tB6 context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LIZ(InterfaceC1659530tB6 context) {
                VideoControl videoControl;
                Intrinsics.checkNotNullParameter(context, "context");
                Aweme aweme = this.a;
                if (aweme != null && aweme.getQuestionnaireState() == QuestionnaireState.QuestionnaireShown.getState()) {
                    Aweme aweme2 = this.a;
                    if (aweme2 != null && (videoControl = aweme2.getVideoControl()) != null) {
                        videoControl.draftProgressBar = 0;
                    }
                    EventBus.getDefault().post(new C895903Vi("feedCardShowContainer", new JSONObject().put("eventName", "feedCardShowContainer").put("data", this.c)));
                    EventBus.getDefault().post(new C895903Vi("feedCardHideActionArea", new JSONObject().put("eventName", "feedCardHideActionArea").put("data", this.c)));
                }
            }

            @Override // X.InterfaceC1653600t1X
            public final void LIZLLL(FeedPlayProgressParam param) {
                Aweme aweme;
                Aweme aweme2;
                FeedEventCardInfo feedEventCardInfo;
                FeedEventCardClientData feedEventCardClientData;
                int iRoundToInt;
                VideoControl videoControl;
                Intrinsics.checkNotNullParameter(param, "param");
                if (!this.e) {
                    return;
                }
                Aweme aweme3 = this.a;
                if (aweme3 != null && aweme3.getDiggClicked() == 1) {
                    return;
                }
                Aweme aweme4 = this.a;
                if (aweme4 != null && aweme4.getCollectClicked() == 1) {
                    return;
                }
                Aweme aweme5 = this.a;
                if ((aweme5 != null && aweme5.getDislikeClicked() == 1) || (aweme = this.a) == null || aweme.getQuestionnaireState() != QuestionnaireState.QuestionnaireNone.getState() || (aweme2 = this.a) == null || (feedEventCardInfo = aweme2.feedEventCardInfo) == null || (feedEventCardClientData = feedEventCardInfo.clientData) == null || (iRoundToInt = MathKt__MathJVMKt.roundToInt(param.LJFF())) < feedEventCardClientData.getPopUpMinProgress() || iRoundToInt > feedEventCardClientData.getPopUpMaxProgress()) {
                    return;
                }
                Aweme aweme6 = this.a;
                if (aweme6 != null) {
                    aweme6.setQuestionnaireState(QuestionnaireState.QuestionnaireShown.getState());
                }
                Aweme aweme7 = this.a;
                if (aweme7 != null && (videoControl = aweme7.getVideoControl()) != null) {
                    videoControl.draftProgressBar = 0;
                }
                EventBus.getDefault().post(new C895903Vi("feedCardShowContainer", new JSONObject().put("eventName", "feedCardShowContainer").put("data", this.d)));
                EventBus.getDefault().post(new C895903Vi("feedCardHideActionArea", new JSONObject().put("eventName", "feedCardHideActionArea").put("data", this.c)));
            }

            @Override // X.InterfaceC1653600t1X
            public final void LJIIIIZZ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LJ(Aweme aweme, InterfaceC1659530tB6 feedContext) throws JSONException {
                String aid;
                String aid2;
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                this.a = aweme;
                this.b = feedContext.getContextP();
                JSONObject jSONObject = this.c;
                String str = "";
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                jSONObject.put("group_id", aid);
                JSONObject jSONObject2 = this.d;
                if (aweme != null && (aid2 = aweme.getAid()) != null) {
                    str = aid2;
                }
                jSONObject2.put("group_id", str).put("use_animation", true);
                feedContext.getFeedParamP().getEventType();
            }

            @Override // X.InterfaceC1653600t1X
            public final void LJII(InterfaceC1659530tB6 context, IKitViewService iKitViewService) {
                String str;
                QuestionnaireStruct questionnaireStruct;
                QuestionnaireStruct questionnaireStruct2;
                Intrinsics.checkNotNullParameter(context, "context");
                this.e = true;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Aweme aweme = this.a;
                String str2 = null;
                if (aweme != null && (questionnaireStruct2 = aweme.questionnaire) != null) {
                    str = questionnaireStruct2.taskId;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("task_id", str);
                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
                eventMapBuilderNewBuilder.appendParam("error_code", 0);
                Aweme aweme2 = this.a;
                if (aweme2 != null && (questionnaireStruct = aweme2.questionnaire) != null) {
                    str2 = questionnaireStruct.version;
                }
                eventMapBuilderNewBuilder.appendParam("question_version", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("survey_lynx_load_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.questionnaire.SimpleQuestionBulletHolderCallback", "com.ss.android.ugc.aweme.questionnaire.SimpleQuestionBulletHolderCallback", "onLoadSuccess", "(Lcom/ss/android/ugc/aweme/feed/plato/core/IFeedContext;Lcom/bytedance/ies/bullet/service/base/IKitViewService;)V", "0");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LJIIIZ(InterfaceC1659530tB6 context, Throwable th) {
                String str;
                QuestionnaireStruct questionnaireStruct;
                QuestionnaireStruct questionnaireStruct2;
                Intrinsics.checkNotNullParameter(context, "context");
                this.e = false;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Aweme aweme = this.a;
                String str2 = null;
                if (aweme != null && (questionnaireStruct2 = aweme.questionnaire) != null) {
                    str = questionnaireStruct2.taskId;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("task_id", str);
                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
                eventMapBuilderNewBuilder.appendParam("error_code", -1);
                Aweme aweme2 = this.a;
                if (aweme2 != null && (questionnaireStruct = aweme2.questionnaire) != null) {
                    str2 = questionnaireStruct.version;
                }
                eventMapBuilderNewBuilder.appendParam("question_version", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("survey_lynx_load_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.questionnaire.SimpleQuestionBulletHolderCallback", "com.ss.android.ugc.aweme.questionnaire.SimpleQuestionBulletHolderCallback", "onLoadFail", "(Lcom/ss/android/ugc/aweme/feed/plato/core/IFeedContext;Ljava/lang/Throwable;)V", "0");
            }

            @Override // X.InterfaceC1653600t1X
            public void onJsBroadCastEvent(String eventName, JSONObject optJSONObject) {
                Drawable drawable;
                Integer numValueOf;
                int iIntValue;
                BitmapDrawable bitmapDrawable;
                VideoControl videoControl;
                VideoControl videoControl2;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
                int iHashCode = eventName.hashCode();
                if (iHashCode != -1935850883) {
                    if (iHashCode != 1309413937) {
                        if (iHashCode == 1842043597 && eventName.equals("feedCardSubmitted")) {
                            Aweme aweme = this.a;
                            if (aweme != null) {
                                aweme.setQuestionnaireState(QuestionnaireState.QuestionnaireSubmitted.getState());
                            }
                            Aweme aweme2 = this.a;
                            if (aweme2 != null && (videoControl2 = aweme2.getVideoControl()) != null) {
                                videoControl2.draftProgressBar = 1;
                            }
                            EventBus.getDefault().post(new C895903Vi("feedCardShowActionArea", new JSONObject().put("eventName", "feedCardShowActionArea").put("data", this.c.put("duration", 200L))));
                            return;
                        }
                        return;
                    }
                    if (!eventName.equals("feedCardHideContainer")) {
                        return;
                    }
                    Aweme aweme3 = this.a;
                    if (aweme3 != null) {
                        aweme3.setQuestionnaireState(QuestionnaireState.QuestionnaireClosed.getState());
                    }
                    Aweme aweme4 = this.a;
                    if (aweme4 != null && (videoControl = aweme4.getVideoControl()) != null) {
                        videoControl.draftProgressBar = 1;
                    }
                    EventBus.getDefault().post(new C895903Vi("feedCardShowActionArea", new JSONObject().put("eventName", "feedCardShowActionArea").put("data", this.c.put("duration", 200L))));
                    return;
                }
                if (!eventName.equals("showDUXToast")) {
                    return;
                }
                String strOptString = optJSONObject.optString("toast");
                Context context = this.b;
                if (context == null) {
                    return;
                }
                int iOptInt = optJSONObject.optInt("image_type");
                Integer numValueOf2 = null;
                if (iOptInt != 1) {
                    if (iOptInt != 2) {
                        drawable = null;
                    } else {
                        drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08136b);
                    }
                } else {
                    drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0826c8);
                }
                JSONObject jSONObjectOptJSONObject = optJSONObject.optJSONObject("image_size");
                if (jSONObjectOptJSONObject != null) {
                    numValueOf2 = Integer.valueOf(jSONObjectOptJSONObject.optInt("width"));
                    numValueOf = Integer.valueOf(jSONObjectOptJSONObject.optInt("height"));
                } else {
                    numValueOf = null;
                }
                Resources resources = context.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                int iIntValue2 = 0;
                if (numValueOf2 != null) {
                    iIntValue = numValueOf2.intValue();
                } else {
                    iIntValue = 0;
                }
                if (numValueOf != null) {
                    iIntValue2 = numValueOf.intValue();
                }
                if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null) {
                    drawable = new BitmapDrawable(resources, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapDrawable.getBitmap(), iIntValue, iIntValue2, true));
                }
                DuxToast.showToast(this.b, strOptString, drawable);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJIIIIZZ(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        FeedEventCardClientData feedEventCardClientData;
        String str;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedEventCardClientData = feedEventCardInfo.clientData) != null && feedEventCardClientData.getSurveyStyle() == 3) {
            FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
            if (feedEventCardInfo2 != null) {
                str = feedEventCardInfo2.schema;
            } else {
                str = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Boolean LJI(HunterContext hunterContext, HunterContext hunterContext2) {
        C1677140tdV.LIZ(hunterContext, hunterContext2);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LIZLLL(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        BulletHolderManager.LIZ.getClass();
        return BulletHolderManager.LJ(aweme);
    }
}
