package com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CreateFollowButtonEntity {

    public static final class Result extends BaseResult {
        public String buttonId;
        public String msg;

        public final String getButtonId() {
            return this.buttonId;
        }

        public final String getMsg() {
            return this.msg;
        }

        @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.entity.BaseResult
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GetFileInfoEntity.Result(type=");
            sb.append(this.type);
            sb.append(", buttonId=");
            sb.append(this.buttonId);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setButtonId(String str) {
            this.buttonId = str;
        }

        public final void setMsg(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.msg = str;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type) {
            super(type);
            Intrinsics.checkNotNullParameter(type, "type");
            this.msg = "";
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type, String str) {
            this(type);
            Intrinsics.checkNotNullParameter(type, "type");
            this.buttonId = str;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type, String str, String msg) {
            this(type);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.buttonId = str;
            this.msg = msg;
        }
    }
}
