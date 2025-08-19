package com.bytedance.im.core.internal.task;

import com.bytedance.im.core.client.mi.IIMSdkClient;
import java.util.concurrent.Executor;

/* loaded from: classes37.dex */
public enum ExecutorType {
    DEFAULT { // from class: com.bytedance.im.core.internal.task.ExecutorType.1
        @Override // com.bytedance.im.core.internal.task.ExecutorType
        public Executor getExecutor(IIMSdkClient iIMSdkClient) {
            if (iIMSdkClient == null) {
                return null;
            }
            return iIMSdkClient.getIIMUtilService().getExecutorFactory().LLIIIZ();
        }
    },
    SEND_MESSAGE { // from class: com.bytedance.im.core.internal.task.ExecutorType.2
        @Override // com.bytedance.im.core.internal.task.ExecutorType
        public Executor getExecutor(IIMSdkClient iIMSdkClient) {
            if (iIMSdkClient == null) {
                return null;
            }
            return iIMSdkClient.getIIMUtilService().getExecutorFactory().h0();
        }
    },
    MAX_PRIORITY_SEND_MESSAGE { // from class: com.bytedance.im.core.internal.task.ExecutorType.3
        @Override // com.bytedance.im.core.internal.task.ExecutorType
        public Executor getExecutor(IIMSdkClient iIMSdkClient) {
            if (iIMSdkClient == null) {
                return null;
            }
            return iIMSdkClient.getIIMUtilService().getExecutorFactory().O();
        }
    },
    MAX_PRIORITY_RECEIVE_MESSAGE { // from class: com.bytedance.im.core.internal.task.ExecutorType.4
        @Override // com.bytedance.im.core.internal.task.ExecutorType
        public Executor getExecutor(IIMSdkClient iIMSdkClient) {
            if (iIMSdkClient == null) {
                return null;
            }
            return iIMSdkClient.getIIMUtilService().getExecutorFactory().b1();
        }
    },
    RECEIVE_MESSAGE { // from class: com.bytedance.im.core.internal.task.ExecutorType.5
        @Override // com.bytedance.im.core.internal.task.ExecutorType
        public Executor getExecutor(IIMSdkClient iIMSdkClient) {
            if (iIMSdkClient == null) {
                return null;
            }
            return iIMSdkClient.getIIMUtilService().getExecutorFactory().LLLLLLLLL();
        }
    },
    RECEIVE_MESSAGE_DB { // from class: com.bytedance.im.core.internal.task.ExecutorType.6
        @Override // com.bytedance.im.core.internal.task.ExecutorType
        public Executor getExecutor(IIMSdkClient iIMSdkClient) {
            if (iIMSdkClient == null) {
                return null;
            }
            return iIMSdkClient.getIIMUtilService().getExecutorFactory().LLLLZLLIL();
        }
    },
    INIT_MSG_DB { // from class: com.bytedance.im.core.internal.task.ExecutorType.7
        @Override // com.bytedance.im.core.internal.task.ExecutorType
        public Executor getExecutor(IIMSdkClient iIMSdkClient) {
            if (iIMSdkClient == null) {
                return null;
            }
            return iIMSdkClient.getIIMUtilService().getExecutorFactory().LJJLL();
        }
    },
    MAX_PRIORITY_SINGLE { // from class: com.bytedance.im.core.internal.task.ExecutorType.8
        @Override // com.bytedance.im.core.internal.task.ExecutorType
        public Executor getExecutor(IIMSdkClient iIMSdkClient) {
            if (iIMSdkClient == null) {
                return null;
            }
            return iIMSdkClient.getIIMUtilService().getExecutorFactory().I0();
        }
    },
    NORM_PRIORITY_SINGLE { // from class: com.bytedance.im.core.internal.task.ExecutorType.9
        @Override // com.bytedance.im.core.internal.task.ExecutorType
        public Executor getExecutor(IIMSdkClient iIMSdkClient) {
            if (iIMSdkClient == null) {
                return null;
            }
            return iIMSdkClient.getIIMUtilService().getExecutorFactory().LLIILII();
        }
    };

    public abstract Executor getExecutor(IIMSdkClient iIMSdkClient);
}
