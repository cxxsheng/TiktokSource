package com.ss.android.ugc.aweme.interaction.mention.feed.model;

import X.C1184904dY;
import X.C412280FzL;
import X.C412990G1e;
import X.C413000G1f;
import Y.AConsumerS97S0100000_9;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.interaction.mention.feed.api.MentionFeedApi;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public final class MentionFeedReplyModel {
    public Disposable LIZ;
    public final Set<Pair<String, String>> LIZIZ = new LinkedHashSet();

    /* JADX WARN: Type inference failed for: r0v17, types: [T, io.reactivex.disposables.Disposable] */
    public static void LIZIZ(Integer num, Integer num2, C412990G1e c412990G1e) {
        String json;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markType: ");
        sb.append(num);
        sb.append(", feedType: ");
        sb.append(num2);
        sb.append(", aweme: ");
        sb.append(c412990G1e.LIZ());
        sb.append(", feedViewState: ");
        sb.append(Integer.valueOf(c412990G1e.LIZIZ()));
        CrashlyticsWrapper.log(6, "MomentFeedReplyModel", StringBuilderCache.release(sb));
        if (num != null) {
            num.intValue();
            if (num2 != null) {
                num2.intValue();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                MentionFeedApi mentionFeedApi = C412280FzL.LIZ;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                try {
                    json = GsonProvider.CC.get().getGson().toJson(c412990G1e);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.men2.f.api.men5", "pomenvsta1", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(e.toString());
                    json = null;
                }
                MentionFeedApi mentionFeedApi2 = C412280FzL.LIZ;
                if (json == null) {
                    json = "";
                }
                Observable<BaseResponse> observableObserveOn = mentionFeedApi2.postMentionFeedStats(iIntValue, iIntValue2, json).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                objectRef.element = observableObserveOn.subscribe(new AConsumerS97S0100000_9((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.interaction.mention.feed.model.MentionFeedReplyModel$postMentionViewState$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                        Disposable disposable = objectRef.element;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        return Unit.INSTANCE;
                    }
                }, 32), new AConsumerS97S0100000_9((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.interaction.mention.feed.model.MentionFeedReplyModel$postMentionViewState$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        String message;
                        Throwable th2 = th;
                        if (th2 != null) {
                            message = th2.getMessage();
                        } else {
                            message = null;
                        }
                        CrashlyticsWrapper.log(message);
                        Disposable disposable = objectRef.element;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        return Unit.INSTANCE;
                    }
                }, 32));
            }
        }
    }

    public static void LIZ(final MentionFeedReplyModel mentionFeedReplyModel, Integer num, final String awemeId, final String fromUserId, String str, final int i, int i2) {
        String json;
        final Function1 function1 = null;
        mentionFeedReplyModel.getClass();
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        if (i == 1 && mentionFeedReplyModel.LIZIZ.contains(new Pair(awemeId, fromUserId))) {
            return;
        }
        MentionFeedApi mentionFeedApi = C412280FzL.LIZ;
        String str2 = "";
        try {
            if (!TextUtils.isEmpty(str) && i == 2) {
                if (num != null && num.intValue() == 4) {
                    json = new Gson().toJson(new C413000G1f(fromUserId, awemeId));
                } else {
                    json = new Gson().toJson(new C1184904dY(fromUserId, str));
                }
            } else {
                json = new Gson().toJson(new C413000G1f(fromUserId, awemeId));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.men2.f.api.men5", "poreamenfe", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(e.toString());
            json = null;
        }
        MentionFeedApi mentionFeedApi2 = C412280FzL.LIZ;
        if (json != null) {
            str2 = json;
        }
        Observable<BaseResponse> observableObserveOn = mentionFeedApi2.postMentionFeedStats(i, i2, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        mentionFeedReplyModel.LIZ = observableObserveOn.subscribe(new AConsumerS97S0100000_9((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.interaction.mention.feed.model.MentionFeedReplyModel$postMentionFeedRead$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                BaseResponse baseResponse2 = baseResponse;
                if (i == 1) {
                    mentionFeedReplyModel.LIZIZ.add(new Pair<>(awemeId, fromUserId));
                }
                Function1<BaseResponse, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(baseResponse2);
                }
                Disposable disposable = mentionFeedReplyModel.LIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                return Unit.INSTANCE;
            }
        }, 32), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(mentionFeedReplyModel, 215), 32));
    }
}
