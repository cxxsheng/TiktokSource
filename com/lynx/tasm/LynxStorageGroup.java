package com.lynx.tasm;

import com.lynx.tasm.LynxGroup;

/* loaded from: classes7.dex */
public final class LynxStorageGroup extends LynxGroup {

    /* loaded from: classes26.dex */
    public static class LynxStorageGroupBuilder extends LynxGroup.LynxGroupBuilder {
        @Override // com.lynx.tasm.LynxGroup.LynxGroupBuilder
        public LynxStorageGroup build() {
            String strGenerateID;
            String str = this.mGroupName;
            if (this.mHasSetID) {
                strGenerateID = this.mID;
            } else {
                strGenerateID = LynxGroup.generateID();
            }
            return new LynxStorageGroup(str, strGenerateID, this.mPreloadJSPaths, false, this.mEnableCanvas, this.mEnableV8, this.mEnableJSGroupThread);
        }
    }

    public LynxStorageGroup(String str, String str2, String[] strArr, boolean z, boolean z2, boolean z3, Boolean bool) {
        super(str, str2, strArr, z, z2, z3, bool, true);
    }
}
