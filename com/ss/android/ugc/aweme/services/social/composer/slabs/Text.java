package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class Text implements Slab, Serializable {
    public String body;
    public ArrayList<TextMarker> markers = new ArrayList<>();
    public String title;

    public final String getBody() {
        return this.body;
    }

    public final ArrayList<TextMarker> getMarkers() {
        return this.markers;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setBody(String str) {
        this.body = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final HashTagMarker hashtagMarker(Function1<? super HashTagMarker, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        HashTagMarker hashTagMarker = new HashTagMarker();
        initMarker(hashTagMarker, init);
        return hashTagMarker;
    }

    public final MentionMarker mentionMarker(Function1<? super MentionMarker, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        MentionMarker mentionMarker = new MentionMarker();
        initMarker(mentionMarker, init);
        return mentionMarker;
    }

    private final <T extends TextMarker> T initMarker(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.markers.add(t2);
        return t2;
    }
}
