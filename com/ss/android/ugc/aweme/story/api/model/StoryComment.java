package com.ss.android.ugc.aweme.story.api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes18.dex */
public class StoryComment extends ModelChecker {

    @SerializedName("cid")
    public String a;

    @SerializedName("text")
    public String b;

    @SerializedName("aweme_id")
    public String c;

    @SerializedName("create_time")
    public int d;

    @SerializedName("digg_count")
    public int e;

    @SerializedName("status")
    public int f;

    @SerializedName("user")
    public User g;

    @SerializedName("reply_id")
    public String h;

    @SerializedName("user_digged")
    public int i;

    @SerializedName("reply_comment")
    public List<StoryComment> j;

    @SerializedName("label_text")
    public String k;

    @SerializedName("label_type")
    public int l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("forward_id")
    public String f12868m;

    @SerializedName("reply_comment_total")
    public int n;

    @SerializedName("reply_to_reply_id")
    public String o;

    @SerializedName("reply_to_username")
    public String p;

    @SerializedName("reply_to_userid")
    public String q;
}
