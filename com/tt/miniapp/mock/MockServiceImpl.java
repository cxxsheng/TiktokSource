package com.tt.miniapp.mock;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.mock.MockService;
import com.coremedia.iso.boxes.MetaBox;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MockServiceImpl extends MockService {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MockServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.appbase.mock.MockService
    public JSONObject stopMock(String mockType) {
        AbsMockHandler suffixMetaMockHandler;
        Intrinsics.checkNotNullParameter(mockType, "mockType");
        int iHashCode = mockType.hashCode();
        if (iHashCode != -2081766861) {
            if (iHashCode != 3347973) {
                if (iHashCode != 1434631203 || !mockType.equals("settings")) {
                    return null;
                }
                suffixMetaMockHandler = new SettingsMockHandler(getAppContext());
            } else {
                if (!mockType.equals(MetaBox.TYPE)) {
                    return null;
                }
                suffixMetaMockHandler = new MetaMockHandler(getAppContext());
            }
        } else {
            if (!mockType.equals("suffix_meta")) {
                return null;
            }
            suffixMetaMockHandler = new SuffixMetaMockHandler(getAppContext());
        }
        return suffixMetaMockHandler.stopMock();
    }

    @Override // com.bytedance.bdp.appbase.mock.MockService
    public JSONObject startMock(String mockType, JSONObject mockParam) {
        AbsMockHandler suffixMetaMockHandler;
        Intrinsics.checkNotNullParameter(mockType, "mockType");
        Intrinsics.checkNotNullParameter(mockParam, "mockParam");
        int iHashCode = mockType.hashCode();
        if (iHashCode != -2081766861) {
            if (iHashCode != 3347973) {
                if (iHashCode != 1434631203 || !mockType.equals("settings")) {
                    return null;
                }
                suffixMetaMockHandler = new SettingsMockHandler(getAppContext());
            } else {
                if (!mockType.equals(MetaBox.TYPE)) {
                    return null;
                }
                suffixMetaMockHandler = new MetaMockHandler(getAppContext());
            }
        } else {
            if (!mockType.equals("suffix_meta")) {
                return null;
            }
            suffixMetaMockHandler = new SuffixMetaMockHandler(getAppContext());
        }
        return suffixMetaMockHandler.startMock(mockParam);
    }
}
