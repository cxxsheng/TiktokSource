package kotlin.jvm.internal;

import X.C083V;
import X.C0YXC;
import X.C13HX;
import X.C1667150tNO;
import X.C1686390tsQ;
import X.C1B63;
import X.C551110Lcg;
import X.InterfaceC2203121B4h;
import X.InterfaceC791210Uu4;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.HangoutQuestionCacheComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor;
import com.ss.android.ugc.aweme.groot.log.QuestionnaireAILogger;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import com.ss.android.ugc.aweme.groot.model.QuestionnaireInfo;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.card.questionnaire.LongVideoQuestionCacheComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.QuestionCacheComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import com.ss.ugc.aweme.QuestionnaireStruct;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ALambdaS166S1200000_40 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS166S1200000_40 aLambdaS166S1200000_40) {
        FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate = (FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS166S1200000_40.l2;
        String str = aLambdaS166S1200000_40.s0;
        return (C083V) iFeedDataContextDelegate.LJIIZILJ(str, "delete", new ALambdaS121S1200000_40(iFeedDataContextDelegate, (DeleteParams) aLambdaS166S1200000_40.l1, str, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS166S1200000_40 aLambdaS166S1200000_40) {
        ((LongVideoQuestionCacheComponent) aLambdaS166S1200000_40.l2).LJIIIIZZ().withState(new ALambdaS121S1200000_40(aLambdaS166S1200000_40.s0, (QuestionCache) aLambdaS166S1200000_40.l1, (LongVideoQuestionCacheComponent) aLambdaS166S1200000_40.l2, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS166S1200000_40 aLambdaS166S1200000_40) {
        ((DVideoPreloadManager) aLambdaS166S1200000_40.l2).LIZLLL.LJJIJIL(aLambdaS166S1200000_40.s0, (InterfaceC791210Uu4) aLambdaS166S1200000_40.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS166S1200000_40 aLambdaS166S1200000_40) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Integer num = (Integer) aLambdaS166S1200000_40.l2;
        Aweme aweme = (Aweme) aLambdaS166S1200000_40.l1;
        String str = aLambdaS166S1200000_40.s0;
        eventMapBuilderNewBuilder.appendParam("is_client_ai_fallback", Boolean.valueOf(C13HX.LIZ));
        String str2 = C13HX.LIZIZ;
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("client_ai_fallback_reason", str2);
        }
        eventMapBuilderNewBuilder.appendParam("threshold", num.intValue());
        eventMapBuilderNewBuilder.appendParam("aweme_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getGroupId());
        eventMapBuilderNewBuilder.appendParam("from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("life_reached_feed_button_play_progress", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.NearbyTabLandGuide", "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.NearbyTabLandGuide$triggerByProgressWithClientAi$1", "invoke", "()V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS166S1200000_40 aLambdaS166S1200000_40) {
        JSONObject jSONObjectOrNull;
        String taskId;
        String schema;
        String feData;
        String version;
        int popUpMinProgress;
        int popUpMaxProgress;
        String backgroundUrl;
        String extra;
        QuestionnaireInfo questionnaireInfoLJJLJ = ((QuestionCache) aLambdaS166S1200000_40.l1).LJJLJ();
        String strOptString = null;
        if (questionnaireInfoLJJLJ != null && (extra = questionnaireInfoLJJLJ.getExtra()) != null) {
            jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(extra);
        } else {
            jSONObjectOrNull = null;
        }
        QuestionnaireStruct questionnaireStruct = new QuestionnaireStruct();
        QuestionCache questionCache = (QuestionCache) aLambdaS166S1200000_40.l1;
        QuestionnaireInfo questionnaireInfoLJJLJ2 = questionCache.LJJLJ();
        if (questionnaireInfoLJJLJ2 != null) {
            taskId = questionnaireInfoLJJLJ2.getTaskId();
        } else {
            taskId = null;
        }
        questionnaireStruct.taskId = taskId;
        QuestionnaireInfo questionnaireInfoLJJLJ3 = questionCache.LJJLJ();
        if (questionnaireInfoLJJLJ3 != null) {
            schema = questionnaireInfoLJJLJ3.getSchema();
        } else {
            schema = null;
        }
        questionnaireStruct.schema = schema;
        QuestionnaireInfo questionnaireInfoLJJLJ4 = questionCache.LJJLJ();
        if (questionnaireInfoLJJLJ4 != null) {
            feData = questionnaireInfoLJJLJ4.getFeData();
        } else {
            feData = null;
        }
        questionnaireStruct.feData = feData;
        QuestionnaireInfo questionnaireInfoLJJLJ5 = questionCache.LJJLJ();
        if (questionnaireInfoLJJLJ5 != null) {
            version = questionnaireInfoLJJLJ5.getVersion();
        } else {
            version = null;
        }
        questionnaireStruct.version = version;
        QuestionnaireInfo questionnaireInfoLJJLJ6 = questionCache.LJJLJ();
        if (questionnaireInfoLJJLJ6 != null) {
            popUpMinProgress = questionnaireInfoLJJLJ6.getPopUpMinProgress();
        } else {
            popUpMinProgress = 0;
        }
        questionnaireStruct.popUpMinProgress = popUpMinProgress;
        QuestionnaireInfo questionnaireInfoLJJLJ7 = questionCache.LJJLJ();
        if (questionnaireInfoLJJLJ7 != null) {
            popUpMaxProgress = questionnaireInfoLJJLJ7.getPopUpMaxProgress();
        } else {
            popUpMaxProgress = 100;
        }
        questionnaireStruct.popUpMaxProgress = popUpMaxProgress;
        QuestionnaireInfo questionnaireInfoLJJLJ8 = questionCache.LJJLJ();
        if (questionnaireInfoLJJLJ8 != null && (backgroundUrl = questionnaireInfoLJJLJ8.getBackgroundUrl()) != null) {
            strOptString = backgroundUrl;
        } else if (jSONObjectOrNull != null) {
            strOptString = jSONObjectOrNull.optString("background_url");
        }
        questionnaireStruct.backgroundUrl = strOptString;
        Lazy lazy = QuestionnaireAILogger.LIZ;
        String value = ((QuestionCacheComponent) aLambdaS166S1200000_40.l2).LJIILIIL().getScene().getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send inner questionnaire insert event: aweme_id = ");
        sb.append(aLambdaS166S1200000_40.s0);
        QuestionnaireAILogger.LIZIZ(value, StringBuilderCache.release(sb));
        EventBusWrapper.post(new C1667150tNO(aLambdaS166S1200000_40.s0, questionnaireStruct, ((QuestionCache) aLambdaS166S1200000_40.l1).LJJLIIJ()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS166S1200000_40 aLambdaS166S1200000_40) {
        String aid;
        String aid2;
        JSONObject jSONObjectOrNull;
        String taskId;
        String schema;
        String feData;
        String version;
        int popUpMinProgress;
        int popUpMaxProgress;
        boolean z;
        String backgroundUrl;
        String extra;
        InterfaceC2203121B4h dataContext = ((HangoutQuestionCacheComponent) aLambdaS166S1200000_40.l2).LJIILIIL().getDataContext();
        String str = aLambdaS166S1200000_40.s0;
        QuestionCache questionCache = (QuestionCache) aLambdaS166S1200000_40.l1;
        HangoutQuestionCacheComponent hangoutQuestionCacheComponent = (HangoutQuestionCacheComponent) aLambdaS166S1200000_40.l2;
        int i = 0;
        for (Aweme aweme : dataContext) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Aweme aweme2 = aweme;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertHangoutQuestion in 1 ");
            String strOptString = null;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(" vs ");
            sb.append(str);
            StringBuilderCache.release(sb);
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            if (Intrinsics.areEqual(aid2, str)) {
                QuestionnaireInfo questionnaireInfoLJJLJ = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ != null && (extra = questionnaireInfoLJJLJ.getExtra()) != null) {
                    jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(extra);
                } else {
                    jSONObjectOrNull = null;
                }
                QuestionnaireStruct questionnaireStruct = new QuestionnaireStruct();
                QuestionnaireInfo questionnaireInfoLJJLJ2 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ2 != null) {
                    taskId = questionnaireInfoLJJLJ2.getTaskId();
                } else {
                    taskId = null;
                }
                questionnaireStruct.taskId = taskId;
                QuestionnaireInfo questionnaireInfoLJJLJ3 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ3 != null) {
                    schema = questionnaireInfoLJJLJ3.getSchema();
                } else {
                    schema = null;
                }
                questionnaireStruct.schema = schema;
                QuestionnaireInfo questionnaireInfoLJJLJ4 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ4 != null) {
                    feData = questionnaireInfoLJJLJ4.getFeData();
                } else {
                    feData = null;
                }
                questionnaireStruct.feData = feData;
                QuestionnaireInfo questionnaireInfoLJJLJ5 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ5 != null) {
                    version = questionnaireInfoLJJLJ5.getVersion();
                } else {
                    version = null;
                }
                questionnaireStruct.version = version;
                QuestionnaireInfo questionnaireInfoLJJLJ6 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ6 != null) {
                    popUpMinProgress = questionnaireInfoLJJLJ6.getPopUpMinProgress();
                } else {
                    popUpMinProgress = 0;
                }
                questionnaireStruct.popUpMinProgress = popUpMinProgress;
                QuestionnaireInfo questionnaireInfoLJJLJ7 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ7 != null) {
                    popUpMaxProgress = questionnaireInfoLJJLJ7.getPopUpMaxProgress();
                } else {
                    popUpMaxProgress = 100;
                }
                questionnaireStruct.popUpMaxProgress = popUpMaxProgress;
                QuestionnaireInfo questionnaireInfoLJJLJ8 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ8 != null && (backgroundUrl = questionnaireInfoLJJLJ8.getBackgroundUrl()) != null) {
                    strOptString = backgroundUrl;
                } else if (jSONObjectOrNull != null) {
                    strOptString = jSONObjectOrNull.optString("background_url");
                }
                questionnaireStruct.backgroundUrl = strOptString;
                aweme2.questionnaire = questionnaireStruct;
                aweme2.update(aweme2);
                FragmentActivity activity = hangoutQuestionCacheComponent.LJIILIIL().getFragment().getActivity();
                if (activity != null) {
                    C2AcViewModel c2AcViewModelLIZ = C551110Lcg.LIZ(activity);
                    c2AcViewModelLIZ.d.setValue(str);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("insertSquareQuestion in 4 insertQuestionnaireByAid isNull?:");
                    if (c2AcViewModelLIZ.d == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb2.append(z);
                    StringBuilderCache.release(sb2);
                }
                C1B63 c1b63 = hangoutQuestionCacheComponent.LJIILIIL().getViewContext().LIZ;
                if (c1b63 != null) {
                    c1b63.notifyItemChanged(i);
                }
                Lazy lazy = QuestionnaireAILogger.LIZ;
                QuestionnaireAILogger.LIZIZ(hangoutQuestionCacheComponent.LJIILIIL().getScene().getValue(), "insert aweme: " + str);
            }
            i = i2;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS166S1200000_40 aLambdaS166S1200000_40) {
        String aid;
        String aid2;
        JSONObject jSONObjectOrNull;
        String taskId;
        String schema;
        String feData;
        String version;
        int popUpMinProgress;
        int popUpMaxProgress;
        boolean z;
        String backgroundUrl;
        String extra;
        InterfaceC2203121B4h dataContext = ((com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.questionnaire.QuestionCacheComponent) aLambdaS166S1200000_40.l2).LJIILIIL().getDataContext();
        String str = aLambdaS166S1200000_40.s0;
        QuestionCache questionCache = (QuestionCache) aLambdaS166S1200000_40.l1;
        com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.questionnaire.QuestionCacheComponent questionCacheComponent = (com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.questionnaire.QuestionCacheComponent) aLambdaS166S1200000_40.l2;
        int i = 0;
        for (Aweme aweme : dataContext) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Aweme aweme2 = aweme;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertSquareQuestion in 1 ");
            String strOptString = null;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(" vs ");
            sb.append(str);
            StringBuilderCache.release(sb);
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            if (Intrinsics.areEqual(aid2, str)) {
                QuestionnaireInfo questionnaireInfoLJJLJ = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ != null && (extra = questionnaireInfoLJJLJ.getExtra()) != null) {
                    jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(extra);
                } else {
                    jSONObjectOrNull = null;
                }
                QuestionnaireStruct questionnaireStruct = new QuestionnaireStruct();
                QuestionnaireInfo questionnaireInfoLJJLJ2 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ2 != null) {
                    taskId = questionnaireInfoLJJLJ2.getTaskId();
                } else {
                    taskId = null;
                }
                questionnaireStruct.taskId = taskId;
                QuestionnaireInfo questionnaireInfoLJJLJ3 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ3 != null) {
                    schema = questionnaireInfoLJJLJ3.getSchema();
                } else {
                    schema = null;
                }
                questionnaireStruct.schema = schema;
                QuestionnaireInfo questionnaireInfoLJJLJ4 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ4 != null) {
                    feData = questionnaireInfoLJJLJ4.getFeData();
                } else {
                    feData = null;
                }
                questionnaireStruct.feData = feData;
                QuestionnaireInfo questionnaireInfoLJJLJ5 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ5 != null) {
                    version = questionnaireInfoLJJLJ5.getVersion();
                } else {
                    version = null;
                }
                questionnaireStruct.version = version;
                QuestionnaireInfo questionnaireInfoLJJLJ6 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ6 != null) {
                    popUpMinProgress = questionnaireInfoLJJLJ6.getPopUpMinProgress();
                } else {
                    popUpMinProgress = 0;
                }
                questionnaireStruct.popUpMinProgress = popUpMinProgress;
                QuestionnaireInfo questionnaireInfoLJJLJ7 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ7 != null) {
                    popUpMaxProgress = questionnaireInfoLJJLJ7.getPopUpMaxProgress();
                } else {
                    popUpMaxProgress = 100;
                }
                questionnaireStruct.popUpMaxProgress = popUpMaxProgress;
                QuestionnaireInfo questionnaireInfoLJJLJ8 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ8 != null && (backgroundUrl = questionnaireInfoLJJLJ8.getBackgroundUrl()) != null) {
                    strOptString = backgroundUrl;
                } else if (jSONObjectOrNull != null) {
                    strOptString = jSONObjectOrNull.optString("background_url");
                }
                questionnaireStruct.backgroundUrl = strOptString;
                aweme2.questionnaire = questionnaireStruct;
                aweme2.update(aweme2);
                FragmentActivity activity = questionCacheComponent.LJIILIIL().getFragment().getActivity();
                if (activity != null) {
                    C2AcViewModel c2AcViewModelLIZ = C551110Lcg.LIZ(activity);
                    c2AcViewModelLIZ.d.setValue(str);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("insertSquareQuestion in 4 insertQuestionnaireByAid isNull?:");
                    if (c2AcViewModelLIZ.d == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb2.append(z);
                    StringBuilderCache.release(sb2);
                }
                C1B63 c1b63 = questionCacheComponent.LJIILIIL().getViewContext().LIZ;
                if (c1b63 != null) {
                    c1b63.notifyItemChanged(i);
                }
                Lazy lazy = QuestionnaireAILogger.LIZ;
                QuestionnaireAILogger.LIZIZ(questionCacheComponent.LJIILIIL().getScene().getValue(), "insert aweme: " + str);
            }
            i = i2;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS166S1200000_40 aLambdaS166S1200000_40) {
        String aid;
        JSONObject jSONObjectOrNull;
        String taskId;
        String schema;
        String feData;
        String version;
        int popUpMinProgress;
        int popUpMaxProgress;
        QArchLiveData<String> qArchLiveData;
        String backgroundUrl;
        String extra;
        InterfaceC2203121B4h dataContext = ((QuestionCacheComponent) aLambdaS166S1200000_40.l2).LJIILIIL().getDataContext();
        String str = aLambdaS166S1200000_40.s0;
        QuestionCache questionCache = (QuestionCache) aLambdaS166S1200000_40.l1;
        QuestionCacheComponent questionCacheComponent = (QuestionCacheComponent) aLambdaS166S1200000_40.l2;
        for (Aweme aweme : dataContext) {
            String strOptString = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, str)) {
                QuestionnaireInfo questionnaireInfoLJJLJ = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ != null && (extra = questionnaireInfoLJJLJ.getExtra()) != null) {
                    jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(extra);
                } else {
                    jSONObjectOrNull = null;
                }
                QuestionnaireStruct questionnaireStruct = new QuestionnaireStruct();
                QuestionnaireInfo questionnaireInfoLJJLJ2 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ2 != null) {
                    taskId = questionnaireInfoLJJLJ2.getTaskId();
                } else {
                    taskId = null;
                }
                questionnaireStruct.taskId = taskId;
                QuestionnaireInfo questionnaireInfoLJJLJ3 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ3 != null) {
                    schema = questionnaireInfoLJJLJ3.getSchema();
                } else {
                    schema = null;
                }
                questionnaireStruct.schema = schema;
                QuestionnaireInfo questionnaireInfoLJJLJ4 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ4 != null) {
                    feData = questionnaireInfoLJJLJ4.getFeData();
                } else {
                    feData = null;
                }
                questionnaireStruct.feData = feData;
                QuestionnaireInfo questionnaireInfoLJJLJ5 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ5 != null) {
                    version = questionnaireInfoLJJLJ5.getVersion();
                } else {
                    version = null;
                }
                questionnaireStruct.version = version;
                QuestionnaireInfo questionnaireInfoLJJLJ6 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ6 != null) {
                    popUpMinProgress = questionnaireInfoLJJLJ6.getPopUpMinProgress();
                } else {
                    popUpMinProgress = 0;
                }
                questionnaireStruct.popUpMinProgress = popUpMinProgress;
                QuestionnaireInfo questionnaireInfoLJJLJ7 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ7 != null) {
                    popUpMaxProgress = questionnaireInfoLJJLJ7.getPopUpMaxProgress();
                } else {
                    popUpMaxProgress = 100;
                }
                questionnaireStruct.popUpMaxProgress = popUpMaxProgress;
                QuestionnaireInfo questionnaireInfoLJJLJ8 = questionCache.LJJLJ();
                if (questionnaireInfoLJJLJ8 != null && (backgroundUrl = questionnaireInfoLJJLJ8.getBackgroundUrl()) != null) {
                    strOptString = backgroundUrl;
                } else if (jSONObjectOrNull != null) {
                    strOptString = jSONObjectOrNull.optString("background_url");
                }
                questionnaireStruct.backgroundUrl = strOptString;
                aweme.questionnaire = questionnaireStruct;
                aweme.update(aweme);
                C1686390tsQ c1686390tsQLIZIZ = C0YXC.LIZIZ(questionCacheComponent.LJIILIIL().getFragment().getActivity());
                if (c1686390tsQLIZIZ != null && (qArchLiveData = c1686390tsQLIZIZ.f3644m) != null) {
                    qArchLiveData.postValue(str);
                }
                Lazy lazy = QuestionnaireAILogger.LIZ;
                String value = questionCacheComponent.LJIILIIL().getScene().getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insert aweme: ");
                sb.append(str);
                QuestionnaireAILogger.LIZIZ(value, StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S1200000_40(Integer num, Aweme aweme, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = num;
        this.l1 = aweme;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S1200000_40(FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate, String str, DeleteParams deleteParams, int i) {
        super(0);
        this.$t = i;
        this.l2 = iFeedDataContextDelegate;
        this.s0 = str;
        this.l1 = deleteParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S1200000_40(HangoutQuestionCacheComponent hangoutQuestionCacheComponent, String str, QuestionCache questionCache, int i) {
        super(0);
        this.$t = i;
        this.l2 = hangoutQuestionCacheComponent;
        this.s0 = str;
        this.l1 = questionCache;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S1200000_40(com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.questionnaire.QuestionCacheComponent questionCacheComponent, String str, QuestionCache questionCache, int i) {
        super(0);
        this.$t = i;
        this.l2 = questionCacheComponent;
        this.s0 = str;
        this.l1 = questionCache;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S1200000_40(QuestionCacheComponent questionCacheComponent, String str, QuestionCache questionCache, int i) {
        super(0);
        this.$t = i;
        this.l2 = questionCacheComponent;
        this.s0 = str;
        this.l1 = questionCache;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS166S1200000_40(DVideoPreloadManager dVideoPreloadManager, DVideoPreloadManager dVideoPreloadManager2, String str, InterfaceC791210Uu4<String> interfaceC791210Uu4) {
        super(0);
        this.$t = interfaceC791210Uu4;
        this.l2 = dVideoPreloadManager;
        this.s0 = dVideoPreloadManager2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S1200000_40(LongVideoQuestionCacheComponent longVideoQuestionCacheComponent, String str, QuestionCache questionCache, int i) {
        super(0);
        this.$t = i;
        this.l2 = longVideoQuestionCacheComponent;
        this.s0 = str;
        this.l1 = questionCache;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS166S1200000_40(QuestionCache questionCache, QuestionCacheComponent questionCacheComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = questionCache;
        this.l2 = questionCacheComponent;
        this.s0 = str;
    }
}
