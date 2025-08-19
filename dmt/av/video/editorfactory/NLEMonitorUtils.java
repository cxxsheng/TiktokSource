package dmt.av.video.editorfactory;

import X.C0SR4;
import X.C1G59;
import com.bytedance.ies.nle.editor_jni.NLEError;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class NLEMonitorUtils {
    public static final NLEMonitorUtils LIZ = new NLEMonitorUtils();

    public final void onEvent(final String key, final int i, final String str, final long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: dmt.av.video.editorfactory.NLEMonitorUtils.onEvent.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = key;
                    final int i2 = i;
                    final String str3 = str;
                    final long j2 = j;
                    CreativeMonitorExperiment.LJII(str2, new Function1<EventMapBuilder, Unit>() { // from class: dmt.av.video.editorfactory.NLEMonitorUtils.onEvent.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                            int i3;
                            EventMapBuilder creativeMobEvent = eventMapBuilder;
                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                            if (i2 == NLEError.SUCCESS.swigValue()) {
                                i3 = 0;
                            } else {
                                i3 = 1;
                            }
                            creativeMobEvent.appendParam("status", i3);
                            String str4 = str3;
                            if (str4 != null && str4.length() != 0) {
                                JSONObject jSONObject = new JSONObject(str3);
                                HashMap map = new HashMap();
                                Iterator<String> itKeys = jSONObject.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    map.put(next, jSONObject.get(next).toString());
                                }
                                creativeMobEvent.appendParam((Map<? extends String, ? extends String>) map);
                            }
                            long j3 = j2;
                            if (j3 >= 0) {
                                creativeMobEvent.appendParam("duration", j3);
                            }
                            creativeMobEvent.appendParam(EditorMobHelper.LIZ());
                            return Unit.INSTANCE;
                        }
                    });
                }
            });
        } catch (Exception e) {
            C1G59.LJIIIZ(C0SR4.LIZIZ, e);
        }
    }
}
