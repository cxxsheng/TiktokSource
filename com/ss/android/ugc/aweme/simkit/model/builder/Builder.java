package com.ss.android.ugc.aweme.simkit.model.builder;

import X.C01VX;
import X.C20121313hQ;
import X.C20121713hU;
import X.C659570PnE;
import X.InterfaceC20076613aD;
import X.InterfaceC20079613ah;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.video.PlayRequest;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes36.dex */
public class Builder {
    public SimDataBuilder simDataBuilder;

    public PlayRequest buildPlayRequest() {
        return C01VX.LIZ().convertToPlayRequest(buildIPlayRequest());
    }

    public C659570PnE toHistory() {
        SimDataBuilder simDataBuilder = this.simDataBuilder;
        return new C659570PnE(simDataBuilder.sourceID, simDataBuilder.cover);
    }

    public InterfaceC20076613aD buildIPlayRequest() {
        if (!TextUtils.isEmpty(this.simDataBuilder.sourceID)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (C20121713hU c20121713hU : this.simDataBuilder.mPlayItemBuilders) {
                InterfaceC20079613ah interfaceC20079613ahCreatePlayItem = createPlayItem(c20121713hU);
                if (c20121713hU.LJFF == null) {
                    arrayList.add(interfaceC20079613ahCreatePlayItem);
                } else {
                    arrayList2.add(interfaceC20079613ahCreatePlayItem);
                }
            }
            if (arrayList.size() == 0 && this.simDataBuilder.mDashItemBuilder == null) {
                throw new IllegalArgumentException("PlayItem or DashItem is required.");
            }
            return new C20121313hQ(this, arrayList, arrayList2);
        }
        throw new IllegalArgumentException("SourceID is required.");
    }

    public Builder(SimDataBuilder simDataBuilder) {
        this.simDataBuilder = simDataBuilder;
    }

    private InterfaceC20079613ah createPlayItem(final C20121713hU c20121713hU) {
        return new InterfaceC20079613ah() { // from class: X.13hV
            @Override // X.InterfaceC20079613ah
            public final /* synthetic */ int getHeight() {
                return 0;
            }

            @Override // X.InterfaceC20079613ah
            public final /* synthetic */ int getWidth() {
                return 0;
            }

            @Override // X.InterfaceC20079613ah
            public final int LIZ() {
                return c20121713hU.LIZJ;
            }

            @Override // X.InterfaceC20079613ah
            public final String LIZIZ() {
                return this.LIZIZ.simDataBuilder.sourceID;
            }

            @Override // X.InterfaceC20079613ah
            public final String getKey() {
                return c20121713hU.LIZIZ;
            }

            @Override // X.InterfaceC20079613ah
            public final long getSize() {
                return c20121713hU.LJ;
            }

            @Override // X.InterfaceC20079613ah
            public final void getUri() {
                c20121713hU.getClass();
            }

            @Override // X.InterfaceC20079613ah
            public final List<String> getUrls() {
                return c20121713hU.LIZLLL;
            }

            @Override // X.InterfaceC20079613ah
            public final int getBitRate() {
                C20121913hW c20121913hW = c20121713hU.LJFF;
                if (c20121913hW == null) {
                    return 0;
                }
                return c20121913hW.LIZ;
            }

            @Override // X.InterfaceC20079613ah
            public final String getGearName() {
                C20121913hW c20121913hW = c20121713hU.LJFF;
                if (c20121913hW == null) {
                    return null;
                }
                return c20121913hW.LIZIZ;
            }

            @Override // X.InterfaceC20079613ah
            public final int getQualityType() {
                C20121913hW c20121913hW = c20121713hU.LJFF;
                if (c20121913hW == null) {
                    return 0;
                }
                return c20121913hW.LIZJ;
            }
        };
    }
}
