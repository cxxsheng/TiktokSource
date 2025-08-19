package com.ss.android.ugc.aweme.comment.services;

import X.C1051230dLy;
import X.C19L0;
import X.InterfaceC1071440dsZ;
import android.app.Activity;
import android.content.Context;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Single;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public interface CommentDependService {
    public static final C1051230dLy Companion = C1051230dLy.LIZ;

    void commentReplyToIM(Context context, Comment comment, UrlModel urlModel, String str, int i, String str2, String str3, String str4);

    InterfaceC1071440dsZ createCommentVideoTagView(ViewGroup viewGroup);

    void createDialogForComment(Context context, int i, Runnable runnable);

    int getBindPhoneForCommentAB();

    C19L0 getCommentHeaderManager();

    int getIsLongItem(Context context);

    ReplacementSpan getLinkTagSpan(Context context, Aweme aweme, View view);

    long getPlayerManagerCurrentPosition();

    boolean isChallengeToHashTag();

    boolean isSearchMixViewHolder();

    boolean isShowBarrage(VideoCommentPageParam videoCommentPageParam, Aweme aweme);

    void logDetailAdMaskClickReplay(Context context, String str, String str2, String str3);

    void logFeedRawAdComment(Context context, Aweme aweme, String str, JSONObject jSONObject);

    boolean needBindMobile();

    void onEventV3IncludingPoiParams(Aweme aweme, String str, EventMapBuilder eventMapBuilder);

    void onEventV3JsonIncludingPoiParams(Aweme aweme, String str, EventMapBuilder eventMapBuilder);

    Single<String> openDoubleCheck(Activity activity, String str);

    void report(Activity activity, Aweme aweme, String str, String str2);

    void sendAdLog(Context context, Aweme aweme, String str, String str2, String str3, JSONObject jSONObject);
}
