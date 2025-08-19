package com.ss.android.ugc.aweme.comment.param;

import X.AbstractC1049810dJg;
import X.C1052020dNF;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.PasteEditMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentPublishParameters extends AbstractC1049810dJg implements Cloneable {
    public String A;
    public String B;
    public String C;
    public boolean D;
    public String E;
    public String F;
    public User G;
    public int H;
    public Integer I;
    public String L;
    public boolean j;

    /* renamed from: m, reason: collision with root package name */
    public String f9001m;
    public Comment n;
    public boolean p;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public String f9002t;
    public boolean u;
    public CommentRoot<?> w;
    public InputContent y;
    public int z;
    public String k = "0";
    public String l = "";
    public Set<Comment> o = new LinkedHashSet();
    public String q = "";
    public String v = "unknown";
    public boolean x = true;

    /* renamed from: J, reason: collision with root package name */
    public PasteEditMethod f9000J = PasteEditMethod.NON_PASTE;
    public int K = -1;

    public final VideoHighLightIds LJFF() {
        Aweme awemeLIZIZ;
        CommentRoot<?> commentRoot = this.w;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        return VideoHighLightIdsKt.LIZ(awemeLIZIZ);
    }

    public final String LIZJ() {
        return CollectionsKt___CollectionsKt.joinToString$default(this.o, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS382S0000000_24.get$arr$(47), 30, null);
    }

    @Override // X.AbstractC1049810dJg
    public final String LIZ() {
        String str;
        String string;
        Comment comment;
        String awemeId;
        CommentRoot<?> commentRoot = this.w;
        if (commentRoot != null) {
            str = commentRoot.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "177")) {
            Comment comment2 = this.n;
            if (comment2 != null) {
                string = Integer.valueOf(comment2.getServiceId()).toString();
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "0") && (comment = this.n) != null && (awemeId = comment.getAwemeId()) != null && awemeId.length() != 0) {
                Comment comment3 = this.n;
                if (comment3 == null) {
                    return null;
                }
                return comment3.getAwemeId();
            }
        }
        return C1052020dNF.LJ(this.w, this.f9001m);
    }

    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final CommentPublishParameters clone() {
        CommentPublishParameters commentPublishParameters = new CommentPublishParameters();
        commentPublishParameters.j = this.j;
        commentPublishParameters.k = this.k;
        commentPublishParameters.l = this.l;
        commentPublishParameters.r = this.r;
        commentPublishParameters.s = this.s;
        commentPublishParameters.u = this.u;
        commentPublishParameters.v = this.v;
        commentPublishParameters.x = this.x;
        commentPublishParameters.z = this.z;
        commentPublishParameters.f9001m = LIZ();
        commentPublishParameters.q = this.q;
        commentPublishParameters.a = this.a;
        commentPublishParameters.b = this.b;
        commentPublishParameters.c = this.c;
        commentPublishParameters.d = this.d;
        commentPublishParameters.y = this.y;
        commentPublishParameters.e = this.e;
        commentPublishParameters.f = this.f;
        commentPublishParameters.g = this.g;
        Map<String, String> map = this.h;
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        commentPublishParameters.h = map;
        commentPublishParameters.i = this.i;
        commentPublishParameters.A = this.A;
        commentPublishParameters.B = this.B;
        commentPublishParameters.D = this.D;
        commentPublishParameters.E = this.E;
        commentPublishParameters.F = this.F;
        commentPublishParameters.G = this.G;
        commentPublishParameters.H = this.H;
        commentPublishParameters.I = this.I;
        commentPublishParameters.f9000J = this.f9000J;
        commentPublishParameters.K = this.K;
        commentPublishParameters.L = this.L;
        return commentPublishParameters;
    }
}
