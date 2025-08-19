package com.ss.android.ugc.aweme.im.sdk.comment;

import X.AbstractC1069140dor;
import X.InterfaceC1066590dkk;
import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.panelv2.base.DefaultChannelKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentLongPressImModel extends AbstractC1069140dor implements InterfaceC1066590dkk {
    public final String j;
    public final CommentRoot<?> k;
    public final Comment l;

    /* renamed from: m, reason: collision with root package name */
    public final IMContact f10671m;
    public final String n;
    public final IUserActiveViewModel o;
    public final Lazy p;
    public final DefaultChannelKey q;

    @Override // X.InterfaceC1066590dkk
    public final IMContact LIZJ() {
        return this.f10671m;
    }

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.q;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return CommentLongPressImItem.class;
    }

    public CommentLongPressImModel(String str, CommentRoot<?> commentRoot, Comment comment, IMContact contact, String schema, IUserActiveViewModel iUserActiveViewModel) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.j = str;
        this.k = commentRoot;
        this.l = comment;
        this.f10671m = contact;
        this.n = schema;
        this.o = iUserActiveViewModel;
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(498));
        this.q = DefaultChannelKey.f67default;
    }
}
