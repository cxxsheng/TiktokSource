package com.ss.android.ugc.playerkit.simapicommon.reporter;

import org.json.JSONObject;

/* loaded from: classes36.dex */
public interface IEvent {
    public static final IEvent DEF = new IEvent() { // from class: com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent.1
        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent
        public final /* synthetic */ void onEvent(String str, String str2, long j) {
            CC.$default$onEvent(this, str, str2, j);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent
        public final /* synthetic */ void onEvent(String str, String str2, String str3) {
            CC.$default$onEvent(this, str, str2, str3);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent
        public final /* synthetic */ void onEvent(String str, JSONObject jSONObject) {
            CC.$default$onEvent(this, str, jSONObject);
        }
    };

    /* renamed from: com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$onEvent(IEvent iEvent, String str, String str2, long j) {
        }

        public static void $default$onEvent(IEvent iEvent, String str, String str2, String str3) {
        }

        public static void $default$onEvent(IEvent iEvent, String str, JSONObject jSONObject) {
        }
    }

    void onEvent(String str, String str2, long j);

    void onEvent(String str, String str2, String str3);

    void onEvent(String str, JSONObject jSONObject);
}
