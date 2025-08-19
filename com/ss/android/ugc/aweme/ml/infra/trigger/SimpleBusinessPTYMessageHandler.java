package com.ss.android.ugc.aweme.ml.infra.trigger;

import X.AnonymousClass1322;
import X.C19948512ue;
import X.C470830IRq;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.ss.android.ugc.aweme.ml.infra.TriggerEvent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SimpleBusinessPTYMessageHandler implements PTYMessageHandler {
    public String business;
    public final ArrayList<Pair<TriggerEvent, AnonymousClass1322>> handlers;

    public final String getBusiness() {
        return this.business;
    }

    public final boolean isEmpty() {
        return this.handlers.isEmpty();
    }

    public final void setBusiness(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.business = str;
    }

    public SimpleBusinessPTYMessageHandler(String business) {
        Intrinsics.checkNotNullParameter(business, "business");
        this.business = business;
        this.handlers = new ArrayList<>();
    }

    @Override // com.bytedance.pitaya.api.PTYMessageHandler
    public JSONObject onMessage(JSONObject message) {
        Intrinsics.checkNotNullParameter(message, "message");
        synchronized (this.handlers) {
            Iterator<Pair<TriggerEvent, AnonymousClass1322>> it = this.handlers.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Pair<TriggerEvent, AnonymousClass1322> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                AnonymousClass1322 second = next.getSecond();
                second.getClass();
                if (second.LIZ.LIZJ) {
                    C19948512ue c19948512ueLIZ = C470830IRq.LIZ(message);
                    if (second.LIZ.LIZIZ(second.LIZIZ, c19948512ueLIZ)) {
                        second.LIZ.LIZ(second.LIZIZ, c19948512ueLIZ);
                    }
                }
            }
        }
        return null;
    }

    public final AnonymousClass1322 removeMsgHandler(TriggerEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        synchronized (this.handlers) {
            Iterator<Pair<TriggerEvent, AnonymousClass1322>> it = this.handlers.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Pair<TriggerEvent, AnonymousClass1322> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Pair<TriggerEvent, AnonymousClass1322> pair = next;
                if (Intrinsics.areEqual(pair.getFirst(), event)) {
                    this.handlers.remove(pair);
                    return pair.getSecond();
                }
            }
            return null;
        }
    }

    public final void addMsgHandler(TriggerEvent event, AnonymousClass1322 handler) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(handler, "handler");
        synchronized (this.handlers) {
            this.handlers.add(new Pair<>(event, handler));
        }
    }
}
