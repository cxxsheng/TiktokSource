package com.ss.android.ugc.aweme.teen.base.utils.track;

import X.C03B7;
import X.C0VSS;
import X.C1067440dm7;
import X.C1298460jmj;
import X.C1309370k4K;
import X.C1972707hK;
import X.InterfaceC1067450dm8;
import X.InterfaceC2205808dp;
import android.content.ContextWrapper;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes22.dex */
public final class TeenTrackMobHelper {
    public static final TeenTrackMobHelper LIZ = new TeenTrackMobHelper();

    public final Map<String, String> read(Object node, List<String> list) {
        Intrinsics.checkNotNullParameter(node, "node");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        appendParam(eventMapBuilderNewBuilder, node, list);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    public final EventMapBuilder appendParam(Map map, EventMapBuilder eventMapBuilder) {
        for (Map.Entry entry : map.entrySet()) {
            eventMapBuilder.appendParam((String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        return eventMapBuilder;
    }

    public final Map filterParams(List list, Map map) {
        if (list == null) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (list.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return TypeIntrinsics.asMutableMap(linkedHashMap);
    }

    public final C0VSS putMobParams(C0VSS c0vss, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(c0vss, "<this>");
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                c0vss.LIZIZ(entry.getKey(), entry.getValue());
            }
        }
        return c0vss;
    }

    public final void fillTrackParams(C03B7 params, User user) {
        Intrinsics.checkNotNullParameter(user, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        params.LIZJ(user.getUid(), "to_user_id", false, "default");
        params.LIZJ(user.getUid(), "author_id", false, "default");
        String strLJFF = C1972707hK.LIZ.LJFF(user.getRequestId());
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getLogPbString(...)");
        params.LIZJ(strLJFF, "log_pb", false, "default");
        params.LIZJ(user.getRequestId(), "impr_id", false, "default");
    }

    public final void fillTrackParams(TeenAlbumInfo teenAlbumInfo, C03B7 params) {
        int iIntValue;
        Integer recordEpisode;
        Intrinsics.checkNotNullParameter(teenAlbumInfo, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        params.LIZJ(teenAlbumInfo.getAlbumId(), "album_id", false, "default");
        params.LIZJ(teenAlbumInfo.getTitle(), "album_title", false, "default");
        params.LIZJ(C1309370k4K.LJIIIIZZ(teenAlbumInfo), "source", false, "default");
        TeenAlbumStatus status = teenAlbumInfo.getStatus();
        if (status != null && (recordEpisode = status.getRecordEpisode()) != null) {
            iIntValue = recordEpisode.intValue();
        } else {
            iIntValue = 0;
        }
        params.LIZJ(Integer.valueOf(iIntValue), "episode_continue", false, "default");
    }

    public final Map<String, Object> readView(View view, List<String> list) {
        InterfaceC1067450dm8 interfaceC1067450dm8;
        InterfaceC1067450dm8 interfaceC1067450dm82;
        InterfaceC2205808dp interfaceC2205808dp;
        C03B7 c03b7 = new C03B7();
        Intrinsics.checkNotNullParameter(C1067440dm7.LIZ, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        View view2 = view;
        while (view2 != null) {
            Object tag = view2.getTag(R.id.z6m);
            if ((tag instanceof InterfaceC2205808dp) && (interfaceC2205808dp = (InterfaceC2205808dp) tag) != null) {
                interfaceC2205808dp.w9(c03b7);
            }
            if (!(view2 instanceof InterfaceC1067450dm8) || (interfaceC1067450dm82 = (InterfaceC1067450dm8) view2) == null) {
                Object tag2 = view2.getTag(R.id.z6n);
                if (!(tag2 instanceof InterfaceC1067450dm8) || (interfaceC1067450dm82 = (InterfaceC1067450dm8) tag2) == null) {
                    Object tag3 = view2.getTag(R.id.z6l);
                    if (!(tag3 instanceof InterfaceC1067450dm8) || (interfaceC1067450dm82 = (InterfaceC1067450dm8) tag3) == null) {
                        Object parent = view2.getParent();
                        if (parent instanceof View) {
                            view2 = (View) parent;
                        } else {
                            view2 = null;
                        }
                    }
                }
            }
            C1067440dm7.LIZ(interfaceC1067450dm82, c03b7);
        }
        Object context = view.getContext();
        if (context != null) {
            if (context instanceof InterfaceC1067450dm8) {
                interfaceC1067450dm8 = (InterfaceC1067450dm8) context;
            } else if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext() instanceof InterfaceC1067450dm8) {
                    Object baseContext = contextWrapper.getBaseContext();
                    Intrinsics.checkNotNull(baseContext, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.track.chain.ITrackNode");
                    interfaceC1067450dm8 = (InterfaceC1067450dm8) baseContext;
                }
            }
            if (interfaceC1067450dm8 != null) {
                C1067440dm7.LIZ(interfaceC1067450dm8, c03b7);
            }
        }
        return C1067440dm7.LIZJ(c03b7, list);
    }

    public final void fillTrackParams(C03B7 params, Aweme aweme) {
        Integer numValueOf;
        String hotId;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        String title = null;
        params.LIZJ(aweme.getAuthorUid(), "author_id", false, "default");
        params.LIZJ(aweme.getAid(), "group_id", false, "default");
        params.LIZJ(aweme.logPb, "log_pb", false, "default");
        params.LIZJ(aweme.getRequestId(), "request_id", false, "default");
        params.LIZJ(aweme.getRequestId(), "impr_id", false, "default");
        params.LIZJ(aweme.getAuthorUid(), "to_user_id", false, "default");
        User author = aweme.getAuthor();
        if (author != null) {
            numValueOf = Integer.valueOf(ModelExtKt.LJIIIZ(author) ? 1 : 0);
        } else {
            numValueOf = null;
        }
        params.LIZJ(numValueOf, "if_follow", false, "default");
        TeenHotSpot teenHotSpot = aweme.teenHotSpot;
        if (teenHotSpot != null) {
            hotId = teenHotSpot.getHotId();
        } else {
            hotId = null;
        }
        params.LIZJ(hotId, "trending_topic_id", false, "default");
        TeenHotSpot teenHotSpot2 = aweme.teenHotSpot;
        if (teenHotSpot2 != null) {
            title = teenHotSpot2.getTitle();
        }
        params.LIZJ(title, "trending_topic_name", false, "default");
    }

    public final void trackEvent(Object trackNode, String eventName, List list) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(trackNode, "trackNode");
        C1298460jmj.LIZ.onEvent(eventName, read(trackNode, list));
    }

    public final EventMapBuilder appendParam(EventMapBuilder eventMapBuilder, Object trackNode, List<String> list) {
        Map<String, Object> linkedHashMap;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(trackNode, "trackNode");
        if (trackNode instanceof InterfaceC1067450dm8) {
            linkedHashMap = C1067440dm7.LIZIZ((InterfaceC1067450dm8) trackNode, CollectionsKt__CollectionsKt.emptyList());
        } else if (trackNode instanceof View) {
            linkedHashMap = readView((View) trackNode, CollectionsKt__CollectionsKt.emptyList());
        } else if (trackNode instanceof InterfaceC2205808dp) {
            C03B7 c03b7 = new C03B7();
            ((InterfaceC2205808dp) trackNode).w9(c03b7);
            linkedHashMap = C1067440dm7.LIZJ(c03b7, CollectionsKt__CollectionsKt.emptyList());
        } else {
            linkedHashMap = new LinkedHashMap<>();
        }
        appendParam(filterParams(list, linkedHashMap), eventMapBuilder);
        return eventMapBuilder;
    }
}
