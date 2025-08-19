package com.ss.ugc.android.cachalot.core.model;

import java.util.List;

/* loaded from: classes15.dex */
public interface NodeEditTransaction {
    NodeEditTransaction LIZ();

    boolean LIZIZ(FeedStructModel feedStructModel);

    boolean LIZJ(FeedStructModel feedStructModel);

    boolean LIZLLL(List<FeedStructModel> list);

    boolean LJ(FeedStructModel feedStructModel);

    boolean commit();

    NodeEditTransaction doNotNotify();

    FeedStructModel getAnchor();

    boolean remove();

    boolean reorder();

    boolean update();
}
